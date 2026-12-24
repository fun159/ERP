# VEE ERP 后端系统

VEE ERP 系统的后端服务，采用微服务架构，提供完整的企业资源规划（ERP）业务功能。

## 技术栈

### 核心框架
- **Spring Boot** 2.1.0.RELEASE - 微服务开发框架
- **Spring Framework** - 依赖注入和 AOP
- **MyBatis** - 持久层框架
- **通用 Mapper** - MyBatis 通用 Mapper 插件
- **PageHelper** - MyBatis 分页插件

### 数据库
- **MySQL** 5.7+ - 关系型数据库
- **Redis** 6.0+ - 缓存和会话管理

### 安全与认证
- **Apache Shiro** 1.4.0 - 权限管理框架
- **Token** - 基于 Token 的认证机制
- **签名验证** - 接口安全签名

### 其他组件
- **Druid** 1.1.10 - 数据库连接池
- **Swagger** 2.9.2 - API 文档生成
- **FastJSON** 1.2.56 - JSON 处理
- **Guava** 22.0 - Google 核心库
- **EasyPoi** 4.1.0 - Excel 导入导出

## 项目架构

### 模块结构
```
vee-erp-system/
├── vee-erp-admin-api/      # 管理端 API 服务
├── vee-erp-client-api/     # 客户端 API 服务
├── vee-erp-wms/            # 仓库管理系统模块
├── vee-erp-contract/       # 合同管理模块
├── vee-erp-wf/             # 工作流模块
├── vee-erp-maindata/       # 主数据管理模块
└── pom.xml                 # 父项目 POM 配置
```

### 架构特点
- **微服务架构**：按业务领域拆分独立服务
- **分层设计**：Controller → Service → Mapper 三层架构
- **缓存机制**：基于 Redis 的多级缓存
- **事务管理**：声明式事务，支持只读优化
- **权限控制**：基于 Shiro 的 RBAC 权限模型
- **API 规范**：RESTful API 设计，Swagger 文档

### 各模块说明

#### 1. vee-erp-admin-api (端口: 8890)
管理后台 API 服务，提供以下功能：
- 用户、角色、权限管理
- 系统配置管理
- 代码生成器
- 数据字典管理
- 菜单管理
- 部门管理

#### 2. vee-erp-client-api (端口: 8891)
客户端 API 服务，提供：
- 客户端业务接口
- 小程序接口
- 移动端接口

#### 3. vee-erp-wms
仓库管理系统模块，包含：
- 库存管理
- 入库/出库管理
- 库位管理
- 盘点管理

#### 4. vee-erp-contract
合同管理模块

#### 5. vee-erp-wf
工作流模块，集成 vee_flow 工作流引擎

#### 6. vee-erp-maindata
主数据管理模块，负责基础数据管理

## 环境要求

- **JDK**: 1.8+
- **Maven**: 3.3+
- **MySQL**: 5.7+
- **Redis**: 6.0+

## 配置说明

### 数据库配置
在 `application-{env}.properties` 中配置：
```properties
spring.datasource.druid.url=jdbc:mysql://host:port/database?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=utf-8
spring.datasource.druid.username=用户名
spring.datasource.druid.password=密码
```

### Redis 配置
```properties
spring.redis.host=Redis服务器地址
spring.redis.port=6379
spring.redis.password=密码（如有）
```

### 工作流配置
```properties
# 工作流引擎地址
wf.baseUrl=http://134.175.110.180:8088
# 客户端回调地址
wf.client.baseUrl=http://localhost:8880
```

### 环境切换
通过 `spring.profiles.active` 切换环境：
- `dev` - 开发环境
- `test` - 测试环境
- `pro` - 生产环境

## 启动步骤

### 1. 准备工作
确保已安装并启动：
- MySQL 数据库
- Redis 服务

### 2. 数据库初始化
执行 SQL 脚本创建数据库和表结构（如有提供）

### 3. 修改配置
编辑各模块的 `application-{env}.properties` 文件，配置数据库和 Redis 连接信息

### 4. 构建项目
```bash
# 在项目根目录执行
mvn clean install
```

### 5. 启动服务

#### 方式一：IDE 启动
在 IDE 中运行各模块的主类（带 @SpringBootApplication 注解的类）

#### 方式二：命令行启动
```bash
# 启动管理端 API
cd vee-erp-admin-api
mvn spring-boot:run

# 启动客户端 API
cd vee-erp-client-api
mvn spring-boot:run
```

#### 方式三：打包运行
```bash
# 打包
mvn clean package

# 运行
cd vee-erp-admin-api/target
java -jar vee-erp-admin-api-1.0-SNAPSHOT.jar
```

### 6. 访问服务

- **管理端 API**: `http://localhost:8890`
- **客户端 API**: `http://localhost:8891`
- **Swagger 文档**: `http://localhost:8890/swagger-ui.html`

## 开发规范

### 事务管理
```java
// 默认每个 Service 方法都开启事务
// 只读方法添加 readOnly
@Transactional(readOnly = true)
public List<User> findList() {
    // ...
}
```

### 缓存使用
```java
// 添加缓存
@Cacheable("permission")
@CacheExpire(expire = 300)  // 单位：秒
public Permission getById(Long id) {
    // ...
}

// 清除缓存
redisService.evict("platform:permission:*");
```

### 权限控制
```java
// 需要 ADMIN 或 USER_SELECT 权限
@RequiresPermissions(value = {"ADMIN", "USER_SELECT"}, logical = Logical.OR)
public Result list() {
    // ...
}
```

### 分页查询
```java
// 使用 PageHelper
PageHelper.startPage(page, size, sort);
PageInfo<User> pageInfo = new PageInfo<>(userService.findList(parameters));
```

### 参数校验
```java
// 使用 @Validated 和 JSR-303 注解
public Result create(@Validated UserDto userDto) {
    // ...
}

// DTO 中的校验
@NotBlank(message = "用户名不允许为空")
private String username;
```

### Mapper 查询
```java
// 简单查询使用通用 Mapper
User user = userMapper.selectByPrimaryKey(id);

// 复杂查询在 Mapper 接口中定义
@Select("SELECT * FROM user WHERE username = #{username}")
User findByUsername(@Param("username") String username);
```

## 常见配置

### 跨域配置
```properties
CROS_ALLOWORIGIN=*
CROS_ALLOWMETHODS=*
CROS_ALLOWCREDENTIALS=true
CROS_ALLOWHEADERS=*
```

### 文件上传限制
```properties
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=30MB
```

### Token 过期时间
```properties
# 2 天（单位：秒）
system.tokenExpire=172800
```

### Session 过期时间
```properties
# 2 天
server.servlet.session.timeout=2d
```

## 接口安全

### 签名机制
每个请求需要包含以下 Header：
- `token`: 用户认证令牌
- `sign`: 请求签名
- `callTimestamp`: 调用时间戳
- `callSource`: 调用来源

签名算法：
```
sign = SHA1(所有参数按字典序排列 + secret)
```

## 日志管理

项目使用 Logback 进行日志管理：
- **日志路径**: `./logs/`
- **日志级别**: INFO
- **日志分类**:
  - `vee_erp.log.*` - 所有日志
  - `vee_erp.info.log.*` - INFO 级别
  - `vee_erp.error.log.*` - ERROR 级别
  - `vee_erp.warn.log.*` - WARN 级别
  - `vee_erp.debug.log.*` - DEBUG 级别
- **日志保留**: 30 天
- **单文件大小**: 10-20MB

## 常见问题

### 1. 数据库连接失败
检查 `application-{env}.properties` 中的数据库配置是否正确

### 2. Redis 连接失败
确认 Redis 服务已启动，检查 host、port、password 配置

### 3. 端口被占用
修改 `application.properties` 中的 `server.port` 配置

### 4. 找不到 application.properties
检查 Maven 构建是否成功，配置文件是否正确复制到 `target/classes` 目录

### 5. 工作流调用失败
检查 `wf.baseUrl` 配置，确保 vee_flow 服务已启动

## 版本信息

- **当前版本**: 1.0-SNAPSHOT
- **Spring Boot**: 2.1.0.RELEASE
- **JDK 版本**: 1.8

## 相关项目

- [vee-erp-admin-web](../vee-erp-admin-web) - 管理后台前端
- [vee_flow](../vee_flow) - 工作流引擎服务
