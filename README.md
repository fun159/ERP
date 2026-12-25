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

### 生产计划验证

从「生产计划 → 生产计划」新增计划。选择「索菲雅洗手液-玫瑰香型（F001）」的 500ml 规格，数量填 5,000，点击「回车添加」，再填写生产员和日期并「提交」。在弹出的商品窗口展开洗手液行，P001 塑料瓶应显示标准数量 5,000、原料库存 1,000 和采购量 4,000。初始化配方包含 P001 一项，供三人复现计算。完整路演数据后续按小组需求补齐。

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
