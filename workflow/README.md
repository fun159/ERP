# VEE Flow 工作流引擎

基于 Flowable 的工作流引擎服务，为 VEE ERP 系统提供灵活的业务流程管理能力。

## 技术栈

### 核心框架
- **Spring Boot** 2.2.0.RELEASE - 微服务开发框架
- **Flowable** 6.4.2 - 工作流引擎
- **Spring Data JPA** - 数据持久化
- **MyBatis** 1.3.1 - 数据库访问

### 数据库
- **PostgreSQL** 42.2.9 - 主数据库（生产推荐）
- **H2** - 内存数据库（开发/测试）

### 工具组件
- **Druid** 1.1.10 - 数据库连接池
- **Swagger** 2.9.2 - API 文档
- **Flyway** 5.2.4 - 数据库版本管理

## 项目架构

### 目录结构
```
vee_flow/
├── backend/                    # 后端服务
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/          # Java 源代码
│   │   │   └── resources/     # 配置文件
│   │   │       ├── application.yml
│   │   │       ├── application-dev.yml
│   │   │       ├── application-test.yml
│   │   │       └── mapper/    # MyBatis 映射文件
│   │   └── test/              # 测试代码
│   └── pom.xml                # Maven 配置
├── pom.xml                    # 父项目配置
└── README.md
```

### 架构特点
- **独立服务**：作为独立的工作流引擎服务运行
- **RESTful API**：提供标准的 REST 接口供外部调用
- **流程管理**：支持 BPMN 2.0 流程定义
- **任务管理**：支持人工任务、自动任务等多种任务类型
- **历史追踪**：完整的流程执行历史记录
- **动态表单**：支持动态表单配置

### 核心功能
- 流程定义管理（创建、部署、删除）
- 流程实例管理（启动、暂停、终止）
- 任务管理（分配、执行、转办、委派）
- 流程变量管理
- 历史数据查询
- 流程监控

## 环境要求

- **JDK**: 1.8+
- **Maven**: 3.3+
- **PostgreSQL**: 9.6+ (生产环境)

## 配置说明

### 数据库配置

#### 开发环境（application-dev.yml）
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/workflow_test
    username: postgres
    password: 123456
```

#### 测试环境（application-test.yml）
根据实际测试环境配置 PostgreSQL 连接

### API 集成配置

工作流引擎需要与 ERP 系统集成，配置外部 API 接口：

```yaml
vee:
  flow:
    config:
      api:
        # 签名密钥
        secretKey: ${ERP_WF_SECRET}
        
        # Token 验证接口
        checkToken: http://134.175.110.180:8891/api/user/checkToken?token={token}
        
        # 文件上传接口
        fileUpload: http://134.175.110.180:8891/api/common/upload/upload
        
        # 用户查询接口
        user-query-api: http://134.175.110.180:8891/api/user/userList?page={page}&size={size}&sort={sort}&tenantId={tenantId}
        
        # 角色查询接口
        role-query-api: http://134.175.110.180:8891/api/role/roleList?page={page}&size={size}&sort={sort}&tenantId={tenantId}
        
        # 组织架构查询接口
        organization-query-api: http://134.175.110.180:8891/api/dept/deptList?tenantId={tenantId}
        
        # 组织用户查询接口
        organization-user-query-Api: http://134.175.110.180:8891/api/user/findByDeptId?tenantId={tenantId}&deptCode={deptCode}&isCascade={isCascade}
```

### 环境切换
通过 `spring.profiles.active` 切换环境：
- `dev` - 开发环境
- `test` - 测试环境

### 服务端口
```yaml
server:
  port: 8088
```

## 启动步骤

### 1. 准备数据库

#### 开发环境（使用 H2）
无需额外配置，H2 会自动创建内存数据库

#### 生产/测试环境（使用 PostgreSQL）
```bash
# 创建数据库
createdb workflow_test -U postgres

# 或使用 psql
psql -U postgres
CREATE DATABASE workflow_test;
```

### 2. 修改配置
编辑 `backend/src/main/resources/application-{env}.yml`：
- 配置数据库连接信息
- 配置外部 API 地址（指向 vee-erp-client-api）

### 3. 构建项目
```bash
# 在项目根目录执行
mvn clean install

# 或只构建 backend 模块
cd backend
mvn clean package
```

### 4. 启动服务

#### 方式一：IDE 启动
在 IDE 中运行 backend 模块的主类（带 @SpringBootApplication 注解）

#### 方式二：Maven 启动
```bash
cd backend
mvn spring-boot:run

# 指定环境
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

#### 方式三：JAR 包启动
```bash
cd backend/target
java -jar backend-0.0.1-SNAPSHOT.jar

# 指定环境
java -jar backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
```

### 5. 验证服务
```bash
# 检查服务健康状态
curl http://localhost:8088/actuator/health

# 访问 Swagger 文档
浏览器打开: http://localhost:8088/swagger-ui.html
```

## API 接口

### 主要接口模块
- **/api/process** - 流程定义相关接口
- **/api/runtime** - 流程实例相关接口
- **/api/task** - 任务相关接口
- **/api/history** - 历史数据查询接口
- **/api/form** - 表单相关接口

### 认证方式
所有接口需要通过 Token 认证：
```
Header: token={用户token}
```

Token 会通过 `checkToken` 接口验证有效性

## 与 ERP 系统集成

### 调用流程
```
vee-erp-admin-web (前端)
    ↓ WF_BASE_API: http://134.175.110.180:8088
vee_flow (工作流引擎:8088)
    ↓ 回调查询用户、角色、部门等数据
vee-erp-client-api (客户端 API:8891)
```

### 被调用接口
工作流引擎提供以下接口供 ERP 系统调用：
- 流程定义的部署和管理
- 流程实例的启动和控制
- 任务的查询和处理

### 回调接口
工作流引擎会调用 ERP 系统的接口：
- Token 验证
- 用户信息查询
- 角色信息查询
- 组织架构查询
- 文件上传

## 数据库表结构

Flowable 会自动创建以下表：
- `ACT_RE_*` - 流程定义相关表
- `ACT_RU_*` - 运行时数据表
- `ACT_HI_*` - 历史数据表
- `ACT_ID_*` - 身份信息表
- `ACT_GE_*` - 通用数据表

Flyway 会自动执行数据库迁移脚本

## 开发说明

### BPMN 流程设计
推荐使用 Flowable Modeler 或 Camunda Modeler 设计流程

### 添加自定义任务
1. 实现 `JavaDelegate` 接口
2. 使用 `@Component` 注解注册为 Spring Bean
3. 在 BPMN 中配置 `flowable:class` 属性

### 流程变量
```java
// 设置流程变量
Map<String, Object> variables = new HashMap<>();
variables.put("申请人", "张三");
runtimeService.startProcessInstanceByKey("processKey", variables);

// 获取流程变量
String applicant = (String) runtimeService.getVariable(executionId, "申请人");
```

## 监控与运维

### 健康检查
```bash
curl http://localhost:8088/actuator/health
```

### 查看流程引擎信息
```bash
curl http://localhost:8088/actuator/info
```

### 日志位置
默认日志输出到控制台，可在 `logback-spring.xml` 中配置日志文件

## 常见问题

### 1. 数据库连接失败
检查 PostgreSQL 服务是否启动，配置信息是否正确

### 2. Flowable 表未创建
确保配置了正确的数据库驱动和 JPA 设置，Flowable 会自动创建表

### 3. Token 验证失败
检查 `checkToken` 接口地址是否正确，ERP 系统是否正常运行

### 4. 外部 API 调用失败
确保 vee-erp-client-api 服务已启动（端口 8891）

### 5. 端口被占用
修改 `application.yml` 中的 `server.port` 配置

## 版本信息

- **当前版本**: 0.0.1-SNAPSHOT
- **Spring Boot**: 2.2.0.RELEASE
- **Flowable**: 6.4.2
- **JDK 版本**: 1.8

## 相关项目

- [vee-erp-system](../vee-erp-system) - ERP 后端服务
- [vee-erp-admin-web](../vee-erp-admin-web) - ERP 管理前端

## 许可证

根据父项目许可证
