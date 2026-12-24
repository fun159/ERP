"""在原本地 Spring Boot 包的副本中更新承运商代码。需要 Python 3 和 JDK 8。"""
import argparse
import io
import os
from pathlib import Path
import subprocess
from tempfile import TemporaryDirectory
from zipfile import ZIP_STORED, ZipFile

ROOT = Path(__file__).resolve().parents[1]
ADMIN = ROOT / "vee-erp-admin-api"
MAIN = ROOT / "vee-erp-maindata/src/main"
RUNTIME = ADMIN / "target/local-runtime"
BASE = RUNTIME / "vee_erp_admin_api.jar"
PKG = "cn/weiyisoft/platform"
DOMAIN = f"{PKG}/domain/maindata"
MAPPER = "mapper/maindata/CarrierMapper.xml"
JOB = f"{PKG}/config/JobRunner.class"


def rewrite(source, dest, replacements, skip=()):
    with ZipFile(source) as src, ZipFile(dest, "w") as dst:
        for entry in src.infolist():
            if entry.filename in skip or entry.filename in replacements:
                continue
            dst.writestr(entry, src.read(entry))
        for name, data in replacements.items():
            # Spring Boot 2 加载内嵌依赖时要求 JAR 条目保持未压缩。
            dst.writestr(name, data, compress_type=ZIP_STORED)


def compile_carrier(src, temp, jdk):
    libraries = temp / "lib"
    classes = temp / "classes"
    libraries.mkdir()
    classes.mkdir()
    for name in src.namelist():
        if name.startswith("BOOT-INF/lib/") and name.endswith(".jar"):
            (libraries / Path(name).name).write_bytes(src.read(name))
        if name.startswith(f"BOOT-INF/classes/{PKG}/aop/") and name.endswith(".class"):
            target = classes / name[len("BOOT-INF/classes/"):]
            target.parent.mkdir(parents=True, exist_ok=True)
            target.write_bytes(src.read(name))
    domain = MAIN / "java" / DOMAIN
    files = [domain / "entity/Carrier.java", domain / "dao/CarrierMapper.java",
             domain / "service/CarrierService.java", *sorted((domain / "dto/carrier").glob("Carrier*.java")),
             ADMIN / f"src/main/java/{PKG}/rest/maindata/CarrierController.java"]
    subprocess.run([str(jdk / "bin/javac.exe"), "-encoding", "UTF-8", "-parameters", "-g",
                    "-classpath", os.pathsep.join([str(classes), str(libraries / "*")]),
                    "-d", str(classes), *map(str, files)], check=True)
    return classes


def build(preview):
    jdk = Path(os.environ.get("CARRIER_JDK", Path.home() / ".jdks/corretto-1.8.0_514"))
    if not (jdk / "bin/javac.exe").is_file():
        raise SystemExit("Set CARRIER_JDK to the JDK 8 directory.")
    if not BASE.is_file():
        raise SystemExit(f"Missing local runtime: {BASE}")
    output = RUNTIME / ("carrier-preview.jar" if preview else "vee_erp_admin_carrier.jar")
    with TemporaryDirectory(dir=RUNTIME) as work:
        temp = Path(work)
        with ZipFile(BASE) as src:
            classes = compile_carrier(src, temp, jdk)
            md, = [p for p in src.namelist() if p.startswith("BOOT-INF/lib/vee-erp-maindata-") and p.endswith(".jar")]
            domain_files = {p.relative_to(classes).as_posix(): p.read_bytes()
                            for p in (classes / DOMAIN).rglob("Carrier*.class")}
            domain_files[MAPPER] = (MAIN / "resources" / MAPPER).read_bytes()
            nested = io.BytesIO()
            rewrite(io.BytesIO(src.read(md)), nested, domain_files)
            controller = f"{PKG}/rest/maindata/CarrierController.class"
            changes = {md: nested.getvalue(), "BOOT-INF/classes/" + controller: (classes / controller).read_bytes()}
            if preview:
                # 并行验证时不重复注册旧实例正在执行的 Quartz 定时任务。
                job, = [p for p in src.namelist() if p.startswith("BOOT-INF/lib/vee_platform_job-") and p.endswith(".jar")]
                no_runner = io.BytesIO()
                rewrite(io.BytesIO(src.read(job)), no_runner, {}, skip={JOB})
                changes[job] = no_runner.getvalue()
        pending = temp / output.name
        rewrite(BASE, pending, changes)
        with ZipFile(pending) as check:
            if check.testzip() or any(check.read(k) != v for k, v in changes.items()):
                raise RuntimeError("JAR verification failed")
        pending.replace(output)
    print(f"Built {output}")


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("--preview", action="store_true", help="Build a separate local preview without the job runner.")
    build(parser.parse_args().preview)
