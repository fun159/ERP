# 新艺 ERP 小组协作基线

本仓库汇总现有新艺 ERP 的前端、后端、公共平台模块和工作流源码。首次提交是三位成员的共同开发起点。

| 路径 | 内容 |
| --- | --- |
| `frontend/` | Vue 2 ERP 管理端 |
| `backend/` | ERP 管理端与业务服务 |
| `platform/` | ERP 后端依赖的公共平台源码 |
| `workflow/` | ERP 采购审批使用的独立工作流项目 |
| `db/mysql/` | MySQL 表结构、菜单字典和 F001/P001 教学数据 |

## 启动 ERP

准备 JDK 8、Maven 3.9、Node.js 12.22、Git，以及带 Compose 的 Docker。前端现有 `node-sass` 使用 Node 12 对应的原生扩展。

**启动数据库和 Redis。** 在仓库根目录打开 PowerShell，第一次运行时复制配置样例。

```powershell
Copy-Item .env.example .env
docker compose up -d --wait mysql redis
```

MySQL 与 Redis 的本机端口分别是 13317、16390。MySQL 首次使用空数据卷时按文件名顺序执行 `db/mysql` 下的 SQL。已有数据卷继续使用自己的数据。

**启动后端。** 在仓库根目录执行：

```powershell
mvn -pl backend/vee-erp-admin-api -am "-Dmaven.test.skip=true" package
$env:ERP_DB_PASSWORD = ((Get-Content .env | Select-String '^ERP_DB_PASSWORD=').Line -split '=', 2)[1]
java "-Dfile.encoding=UTF-8" -jar backend/vee-erp-admin-api/target/vee_erp_admin_api.jar --server.address=127.0.0.1
```

**启动前端。** 在另一个 PowerShell 窗口从仓库根目录执行：

```powershell
Set-Location frontend
npm ci
$env:HOST = '127.0.0.1'
$env:PORT = '8049'
npm run dev
```

进入 [ERP 登录页](http://127.0.0.1:8049/)，使用本地教学账号 `superadmin` 和初始化密码 `ErpTeamDemo!2026`，输入页面验证码。后端端口默认 8893。教学账号适用于本机开发。

### 使用本机 MySQL 和 Redis

已有 MySQL 8、Redis 时，可直接使用本机服务。先创建独立的 `db_vee_erp_wf` 实训库，字符集选 `utf8mb4`，按文件名顺序导入 `db/mysql/01-schema.sql` 至 `10-sales-demo-role.sql`。用已获准访问该库的数据库账号启动后端。在启动 Java 的同一个终端中配置以下变量。

| 环境变量 | 填写内容 |
| --- | --- |
| `ERP_DB_HOST`、`ERP_DB_PORT` | 本机 MySQL 地址和端口 |
| `ERP_DB_USER`、`ERP_DB_PASSWORD` | 实训库账号和密码 |
| `ERP_REDIS_HOST`、`ERP_REDIS_PORT` | 本机 Redis 地址和端口 |
| `ERP_REDIS_PASSWORD` | Redis 配置了密码时填写 |
| `ERP_API_PORT` | ERP 后端端口，默认 8893 |

沿用上面的 Maven 打包与 Java 启动命令，数据库密码使用本机配置。如果改了后端端口，在启动前端的终端同时设置 `ERP_DEV_BASE_API` 和 `ERP_DEV_WS_API`，分别使用 `http://127.0.0.1:端口` 和 `ws://127.0.0.1:端口`。用新版前后端配套启动，登录时输入验证码。

### 生产计划验证

从「生产计划 → 生产计划」新增计划。选择「索菲雅洗手液-玫瑰香型（F001）」的 500ml 规格，数量填 5,000，点击「回车添加」，再填写生产员和日期并「提交」。在弹出的商品窗口展开洗手液行，P001 塑料瓶应显示标准数量 5,000、原料库存 1,000 和采购量 4,000。初始化配方包含 P001 一项，供三人复现计算。完整路演数据后续按小组需求补齐。

### 生产质检独立验证

已启动过的本地数据库先执行一次新增表脚本。首次初始化的数据库会自动加载该脚本。

```powershell
docker compose exec -T mysql sh -c 'MYSQL_PWD="$MYSQL_PASSWORD" mysql --default-character-set=utf8mb4 -uerp_team db_vee_erp_wf < /docker-entrypoint-initdb.d/04-production-result.sql'
```

在自己的开发库执行 `db/demo/production-result.sql`，会生成编号为 `DEMO-C-QC-01` 的待入库测试计划。打开计划详情，在商品行点「生产质检 → 登记 / 查看」，可录入实际 5,000、合格 4,980、不合格 20。保存后再打开，应能看到同一组数据。把合格数改为 4,981 再保存，系统会拒绝并保留原记录。验证数据只用于生产与质检登记。

### 完工入库申请与仓库确认

已有本地数据卷先按顺序应用 04、05 两个 SQL 脚本。05 新建完工入库申请表，外键指向对应的质检记录。

~~~powershell
docker compose exec -T mysql sh -c 'MYSQL_PWD="$MYSQL_PASSWORD" mysql --default-character-set=utf8mb4 -uerp_team db_vee_erp_wf < /docker-entrypoint-initdb.d/05-production-inbound-request.sql'
~~~

1. 对本地演示计划 DEMO-C-QC-01 保存实际 5,000、合格 4,980、不合格 20。
2. 在生产计划明细点「完工入库 → 申请 / 查看」。可申请 4,980，待补产 20。提交 4,980 后显示申请编号和「待仓库确认」，成品库存与已入库数量保持原值。
3. 使用 POST /adminapi/productPlan/inboundRequest 和相同明细提交 4,981，接口拒绝。重复提交 4,980 返回同一申请编号。GET 同路径传 itemId 可读回关联计划和申请数量。
4. B 使用原生产计划详情的「入库」按钮确认。GET /adminapi/productPlan/waitForInboundList 返回申请编号 inboundRequestId 及本次可确认量。POST /adminapi/productPlan/inbound 的相应明细需原样传回 inboundRequestId，并确认整笔申请数量。确认后申请、库存和入库单在同一事务更新。已登记质检的明细必须有待确认申请。未登记质检的旧计划仍按原入库方式处理。
5. 部分合格计划入库 4,980 后仍待入库，缺 20。补产后用累计质检数量更新同一条记录，再申请尚未入库的合格数量。

### 生产领料申请与仓库出库

已有本地数据卷执行 db/mysql/06-production-material-request.sql，刷新字典后计划列表显示「领料待仓库确认」。

1. 准备一张待领料（20）的演示计划，商品用料明细含 P001。记录仓库的 P001 现存量。在详情打开「生成生产计划」，核对用料数量后点「提交领料申请」。
2. 原 POST /adminapi/productPlan/pickMaterial 接收计划商品明细与用料明细，保存申请数量并进入「领料待仓库确认」（25）。提交前后库存相同。重复发起因状态已变化而拒绝。
3. B 用「领料出库」权限进入同一计划详情。GET /adminapi/productPlan/waitForOutboundList 返回仓库、用料及已出库量。POST /adminapi/productPlan/outbound 的每行传 productPlanMaterialId、outboundQuantity 和 expectedOutboundQuantity。最后一项取待出库列表当时的 outboundQuantity。部分确认后再次用旧数量提交会被拒绝。
4. 仓库确认成功才扣减库存。全部申请数量出库后，计划进入待入库（30），可登记质检。旧版本已经由「提交领料」扣过库存的计划保留既有待入库状态。若历史单据库存有差异，由 B 根据历史流水核对。
5. 出库失败后刷新待出库列表，再核对可用量与已出库量。仓库出库单、库存流水与计划用料在同一事务提交。

### 洗手液完整配方演示

新增初始化脚本 db/mysql/07-handwash-demo-recipe.sql。已有教学库先导入该脚本。两条验收用例使用不同的 SKU 和计划量。

- **F001 单物料验收**。在生产计划中直接新增 5,000 瓶。P001 塑料瓶库存为 1,000 个时，预期缺 4,000 个。
- **F001-BOM 路演闭环**。在销售管理中新增「索菲雅洗手液-玫瑰香型（完整配方演示）」500ml 规格，销售 5,000 瓶。完成两级销售审批后，成品已有 1,200 瓶时，生产计划为 3,800 瓶。展开商品检查缺料，再派单生成采购草稿。

完整配方按《基础数据清单》4.1 节 BF-XSY-001 V1.1 的单瓶用量，期初库存按第 8 节录入。原料使用 L，包材使用个或张。以下预期基于首次初始化的实训仓，P001 沿用初始库存 1,000 个。

| 物料 | 单瓶用量 | 3,800 瓶标准用量 | 期初库存 | 缺料 |
| --- | ---: | ---: | ---: | ---: |
| M001 去离子水 | 0.455 L | 1,729 L | 500 L | 1,229 L |
| M003 烷基糖苷 | 0.035 L | 133 L | 150 L | 0 L |
| M004 玫瑰香精 | 0.008 L | 30.4 L | 30 L | 0.4 L |
| M007 防腐剂 | 0.002 L | 7.6 L | 8 L | 0 L |
| P001 塑料瓶 | 1 个 | 3,800 个 | 1,000 个 | 2,800 个 |
| P003 泵头 | 1 个 | 3,800 个 | 1,000 个 | 2,800 个 |
| P005 标签 | 1 张 | 3,800 张 | 500 张 | 3,300 张 |

采购草稿应有 5 行，按物料采购价合计 4,994 元。由采购员打开草稿并选择采购员、供应商后提交，再完成审核、原料检测和仓库入库。入库允许分批，单行数量上限是该行剩余待入库数量。

生产侧提交领料申请，由仓库确认出库。登记实际及合格产量各 3,800 瓶、不合格 0 瓶后提交完工入库申请。仓库确认后回到生产详情，验收「已入库数量 3,800」「本次最多可申请 0」，成品库存应为 5,000 瓶。最后确认销售出库并签收。

DEMO-C-QC-01 用于验证合格数量和待补产。已有数据库再次执行配方脚本会保留库存和配方记录，复测时以页面实际库存重算缺料。

### 销售签收验证

`db/mysql/08-sales-sign-and-customer.sql` 给销售单补了 `sign_time`、`sign_user_name` 两个字段，并按《基础数据清单》写入 5 个演示客户（索菲雅、DAX、美洁、清洁大师、绿色家园），已存在同名客户时不会重复插入。

销售单出库由仓库确认（`outbound_status = 1`）后，订单详情页出现「签收结单」按钮，点击后订单状态置为 90「完成」并记录签收人与签收时间。签收使用带条件更新（`status <> 90 and outbound_status = 1`），重复签收只会成功一次。

订单详情页下方新增「关联单据」表格，通过 `wms_order_relation`（销售单 → 生产计划）和 `wms_outbound.relate_order_sn`（销售单 → 销售出库单）展示由本销售单派生的单据，接口为 `GET adminapi/salesOrder/relatedOrders?orderSn=...`。

### 采购审批工作流

`workflow/` 包含独立的工作流后端和操作界面。需要联调时，用 `docker compose --profile workflow up -d postgres` 启动独立的 PostgreSQL。工作流服务默认使用 8089 端口。流程引擎初始化和采购审批定义部署由采购联调时完成。

## 推送到 GitHub

1. 新建 **Private** 空仓库，创建时跳过 README、.gitignore 和 License 的初始化选项。
2. 在本目录执行下列命令，把 URL 换成 GitHub 新仓库的 HTTPS 地址。

```powershell
git remote add origin https://github.com/YOUR-USER/YOUR-REPO.git
git push -u origin main
git push origin feature/sales feature/purchase-stock feature/production
git ls-remote --heads origin
```

3. 在 GitHub 的 **Settings → Collaborators** 邀请另外两名同学。确认四个分支的初始提交相同。
4. 三人分别克隆仓库，再进入自己的开发分支。

```powershell
git clone https://github.com/YOUR-USER/YOUR-REPO.git
Set-Location YOUR-REPO
git switch feature/production
```

| 分支 | 负责内容 |
| --- | --- |
| `main` | 集成、联调和路演 |
| `feature/sales` | A 的销售订单与审批 |
| `feature/purchase-stock` | B 的采购与库存 |
| `feature/production` | C 的配方、生产和质检 |

完成一批功能就提 Pull Request 到 `main`。每次合并前核对功能、自测场景和数据库改动。共享数据库改动以 SQL 提交到仓库。

## 源码起点

ERP 前端 `dcf6356`、ERP 后端 `490e47e7`、公共平台 `bbc2ead`、工作流 `7c6e638`，并纳入当时的工作区源码。仓库配置使用本地开发环境，初始化数据使用教学样例。
