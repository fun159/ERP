### 事务
- 默认每个service上开启事务，对于只读方法，需要在方法上加上readOnly
```
@Transactional(readOnly = true)
```

### 缓存
- 缓存可以加在service层，也可以直接加在controller层
- 如果需要设置缓存时间，需要配合：CacheExpire使用，单位：秒, 不加CacheExpire这个annonation 系统默认300秒超时时间
- Cacheable中参数，可以相同，代表同一类的缓存，会生成类似如下key的缓存:platform:permission:XXXX
```
@Cacheable("permission")
@CacheExpire(expire = 300)
```

### 清空缓存， 
- 调用RedisService类中的evict方法，参数与Cacheable中的参数需要相匹配
```
redisService.evict("platform:permission:*");
```

### 权限， 
- ADMIN是超级管理员权限
```
@RequiresPermissions(value = {"ADMIN", "USER_SELECT"}, logical = Logical.OR)
```

### 分页
- 通用分页器 https://pagehelper.github.io/
- 用法如下，其中genService.findList无须理会分页相关的参数，比如:limit；也不需要手动写查询总记录数的代码，都由pagehelper动态帮你解决
```
PageHelper.startPage(ParameterUtil.getPage(parameters), ParameterUtil.getSize(parameters), ParameterUtil.getSort(parameters));
PageInfo<GenDto> genPageInfo = new PageInfo<>(this.genService.findList(parameters));
```


### 数据库层
- 使用myabtis通用mapper:https://gitee.com/free/Mapper/wikis/Home
- 增册改查基本可以通过继承来的AbstractService完成
- 如果需要关联查询，可以直接在Mapper接口中实现，跟写原生sql一样
```
@Select("select m.* from  sys_menu m, sys_role_menu rm, sys_role_user ur where m.id = rm.menu_id and ur.role_id = rm.role_id and ur.user_id = #{userId} order by m.sort_by asc")
List<MenuDto> findByUserId(@Param("userId") Long userId);
```
- 再不行，可以在xml中写sql，比如需要判断条件，统计等可以写在mybatis的xml

### 遇到未定义数据库url之类的错误
- 可以去看看target下面是否生成了正确的application.properties,有时候可能是因为某些IDE的原因未能生成出来,此时可以直接copy一份过去重启服务



### 待优化
- 15、生成sql fixed
- 3、创建/编辑必填校验 fixed
- 13、统一创建时间（create_time）,更新时间(update_time)，创建人(create_user_name)，更新人(update_user_name) fixed
- 14、统一生成前后端Controller代码(分页器) fixed
- 9、sql默认生成加入别名  fixed
- 5、生成器, (1)、控制生成哪些模块代码, (2)、配置信息个性化,可选择各自配置 fixed
- 1、代码生成图片选择功能，富文本 fixed
- 2、代码生成下拉组件（配合数据字典） fixed
- 4、生成前端输入框时，长度校验  fixed
- 6、按类型生成相应不同表单（Long， int， decimal，可以选择textarea（20/100）） fixed
- 7、生成前端接口 fixed
- 8、创建，编辑同一个dto,编辑时单独校验id必填 fixed
- 11、分页器按1作为第一页比较合理 fixed
- 10、签名问题解决，post,put 通过json传参 fixed



12、逻辑删除（deleted）
16、建表需要用utf8bpm4
10、缓存优化




### rest 接口参数校验
```
1、@ApiParam(name = "skuSn", value = "规格编码", required = true, example = "test") @NotBlank(message = "规格编码不允许为空") @RequestParam String skuSn
2、public Result<String> editAddress(@Validated AddressDto addressDto) {
```


### Timestamp 
```
1、在swagger中以字符串显示
.directModelSubstitute(Timestamp.class, String.class)

2、序列化与反序列化时做格式化
TimestampConverter
```

### 重试（商品扣减库存，生成编码等场景）
```
try {
    RetryUtil.retry(() -> this.deptService.create(dept), 3, 1, 10);
} catch (Exception e) {
    throw new BusException("保存失败");
}
```



### 待优化
- 菜单优化（缓存，校验必填，组件是否重复）  -- 完成
- 代码生成每个表的配置信息缓存起来  -- 完成
- tab生成 -- 完成
- 富文本编辑器组件 -- ?
- 部门，单选，日期选择，数字，金额  -- 完成
- 导入导出组件 -- ?
- 后台接口安全 -- ?
- 后台数据安全 -- ?
- 上传组件优化（可以设置外观，大小），添加一个可以在前端直接上传到oss的组件(或者引入第三方组件)
- redis问题
- 商户后台个性化（1、登陆页面系统名称，2、logo(包括favicon)，3、工作台，4、首页右上角项目名称）
- 记录当前在线用户信息  -- ？
- 一级非目录菜单，现在一级菜单只能是目录  -- 完成


### 日期在swagger中的格式化显示 ：directModelSubstitute(Timestamp.class, String.class)
```
return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("cn.weiyisoft.platform"))
                .paths(PathSelectors.any())
                .build()
                .directModelSubstitute(Timestamp.class, String.class)
                .globalOperationParameters(headerParams);
```


### 文件上传大小限制
```
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
```

### 上线优化流程

1、加索引
2、压力基准测试
3、调整缓存
4、压力测试
###


### Spring Boot项目启动长时间后，无法上传文件的问题解决方法

```
@Configuration
public class FileUploadConf {
    @Bean
    MultipartConfigElement multipartConfigElement() {
        MultipartConfigFactory factory = new MultipartConfigFactory();

        String location = System.getProperty("user.dir") + "/data/tmp";
        File tmpFile = new File(location);
        if (!tmpFile.exists()) {
            tmpFile.mkdirs();
        }
        factory.setLocation(location);
        return factory.createMultipartConfig();
    }

}
```
###


### hibernate validator 嵌套校验问题，@Valid，@Validated的区别
```
@NotEmpty(message = "商品列表不允许为空")
@ApiModelProperty(value = "商品列表", required = true)
private List<SkuAndNumDto> skuAndNumDtos = Lists.newArrayList();

@Slf4j
@ApiModel
@Data
public class SkuAndNumDto {

    @NotBlank(message = "规格编码不允许为空")
    @ApiModelProperty(value = "规格编码", required = true)
    private String skuSn;


    @Range(min = 0L, max = 99999L)
    @NotNull(message = "数量不允许为空")
    @ApiModelProperty(value = "数量", required = true)
    private BigDecimal skuNumber;


}
这种情况SkuAndNumDto中的校验是不生效的，需要在private List<SkuAndNumDto> skuAndNumDtos = Lists.newArrayList();
加上@Valid

@Valid
@NotEmpty(message = "商品列表不允许为空")
@ApiModelProperty(value = "商品列表", required = true)
private List<SkuAndNumDto> skuAndNumDtos = Lists.newArrayList();


```

### http接口调用
```
HttpUtil
```

### logback日志超过20M后不再打印新日志的问题
```
<?xml version="1.0" encoding="UTF-8"?>
<!--
    scan: 当此属性设置为true时，配置文件如果发生改变，将会被重新加载，默认值为true。
    scanPeriod: 设置监测配置文件是否有修改的时间间隔，如果没有给出时间单位，默认单位是毫秒。
                当scan为true时，此属性生效。默认的时间间隔为1分钟。
    debug: 当此属性设置为true时，将打印出logback内部日志信息，实时查看logback运行状态。默认值为false。
 -->
<configuration scan="false" scanPeriod="60 seconds" debug="false">
    <conversionRule conversionWord="clr" converterClass="org.springframework.boot.logging.logback.ColorConverter" />

    <!--定义日志文件的存储地址 勿在 LogBack 的配置中使用相对路径-->
    <property name="LOG_HOME" value="./logs/" />
    <property name="SYS_NAME" value="vee_mall_admin" />

    <!-- 控制台输出 -->
    <appender name="console" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <!--格式化输出：%d表示日期，%thread表示线程名，%-5level：级别从左显示5个字符宽度%msg：日志消息，%n是换行符-->
            <pattern>%clr(%d{yyyy-MM-dd HH:mm:ss.SSS}){faint} %clr([%thread]){magenta} %clr(%-5level) %clr(%logger{50}){cyan} - %msg%n</pattern>
        </encoder>
    </appender>
    <!-- 按照每天生成日志文件 -->
    <appender name="file.all" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <!-- 追加日志到原文件结尾 -->
        <Prudent>true</Prudent>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <!--日志文件输出的文件名 每小时生成日志文件-->
            <FileNamePattern>${LOG_HOME}/${SYS_NAME}.log.%d{yyyy-MM-dd}.%i.log</FileNamePattern>
            <!--日志文件保留天数-->
            <MaxHistory>30</MaxHistory>
            <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">
                <!-- 除按日志记录之外，还配置了日志文件不能超过10M(默认)，若超过10M，日志文件会以索引0开始， -->
                <maxFileSize>20MB</maxFileSize>
            </timeBasedFileNamingAndTriggeringPolicy>
        </rollingPolicy>
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <!--格式化输出：%d表示日期，%thread表示线程名，%-5level：级别从左显示5个字符宽度 %method 方法名  %L 行数 %msg：日志消息，%n是换行符-->
            <pattern> %d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{56}.%method:%L - %msg%n</pattern>
            <charset>utf-8</charset>
        </encoder>
    </appender>

    <!--info日志统一输出到这里-->
    <appender name="file.info" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <Prudent>true</Prudent>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <!--日志文件输出的文件名 每小时生成日志文件 -->
            <FileNamePattern>${LOG_HOME}/${SYS_NAME}.info.log.%d{yyyy-MM-dd}.%i.log</FileNamePattern>
            <!--日志文件保留天数-->
            <MaxHistory>30</MaxHistory>
            <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">
                <!-- 除按日志记录之外，还配置了日志文件不能超过10M(默认)，若超过10M，日志文件会以索引0开始， -->
                <maxFileSize>10MB</maxFileSize>
            </timeBasedFileNamingAndTriggeringPolicy>
        </rollingPolicy>
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <!--格式化输出：%d表示日期，%thread表示线程名，%-5level：级别从左显示5个字符宽度 %method 方法名  %L 行数 %msg：日志消息，%n是换行符-->
            <pattern> %d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{56}.%method:%L - %msg%n</pattern>
            <charset>utf-8</charset>
        </encoder>
        <!-- 此日志文件只记录info级别的 -->
        <filter class="ch.qos.logback.classic.filter.LevelFilter">
            <level>INFO</level>
            <onMatch>ACCEPT</onMatch>
            <onMismatch>DENY</onMismatch>
        </filter>
    </appender>



    <!--错误日志统一输出到这里-->
    <appender name="file.error" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <Prudent>true</Prudent>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <!--日志文件输出的文件名-->
            <FileNamePattern>${LOG_HOME}/${SYS_NAME}.error.log.%d{yyyy-MM-dd}.%i.log</FileNamePattern>
            <!--日志文件保留天数-->
            <MaxHistory>30</MaxHistory>
            <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">
                <!-- 除按日志记录之外，还配置了日志文件不能超过10M(默认)，若超过10M，日志文件会以索引0开始， -->
                <maxFileSize>10MB</maxFileSize>
            </timeBasedFileNamingAndTriggeringPolicy>
        </rollingPolicy>
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <!--格式化输出：%d表示日期，%thread表示线程名，%-5level：级别从左显示5个字符宽度 %method 方法名  %L 行数 %msg：日志消息，%n是换行符-->
            <pattern> %d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{56}.%method:%L - %msg%n</pattern>
            <charset>utf-8</charset>
        </encoder>
        <!-- 此日志文件只记录error级别的 -->
        <filter class="ch.qos.logback.classic.filter.LevelFilter">
            <level>ERROR</level>
            <onMatch>ACCEPT</onMatch>
            <onMismatch>DENY</onMismatch>
        </filter>
    </appender>

    <!--warn日志统一输出到这里-->
    <appender name="file.warn" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <Prudent>true</Prudent>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <!--日志文件输出的文件名 按小时生成日志-->
            <FileNamePattern>${LOG_HOME}/${SYS_NAME}.warn.log.%d{yyyy-MM-dd}.%i.log</FileNamePattern>
            <!--日志文件保留天数-->
            <MaxHistory>30</MaxHistory>
            <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">
                <!-- 除按日志记录之外，还配置了日志文件不能超过10M(默认)，若超过10M，日志文件会以索引0开始， -->
                <maxFileSize>10MB</maxFileSize>
            </timeBasedFileNamingAndTriggeringPolicy>
        </rollingPolicy>
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <!--格式化输出：%d表示日期，%thread表示线程名，%-5level：级别从左显示5个字符宽度 %method 方法名  %L 行数 %msg：日志消息，%n是换行符-->
            <pattern> %d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{56}.%method:%L - %msg%n</pattern>
            <charset>utf-8</charset>
        </encoder>
        <!-- 此日志文件只记录warn级别的 -->
        <filter class="ch.qos.logback.classic.filter.LevelFilter">
            <level>WARN</level>
            <onMatch>ACCEPT</onMatch>
            <onMismatch>DENY</onMismatch>
        </filter>
    </appender>

    <!--debug级别日志统一输出到这里-->
    <appender name="file.debug" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <Prudent>true</Prudent>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <!--日志文件输出的文件名 按小时生成日志-->
            <FileNamePattern>${LOG_HOME}/${SYS_NAME}.debug.log.%d{yyyy-MM-dd}.%i.log</FileNamePattern>
            <!--日志文件保留天数-->
            <MaxHistory>30</MaxHistory>
            <!-- 除按日志记录之外，还配置了日志文件不能超过5M，若超过5M，日志文件会以索引0开始，命名日志文件，例如console-debug.2018-08-24-09.1.log -->
            <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">
                <maxFileSize>10MB</maxFileSize>
            </timeBasedFileNamingAndTriggeringPolicy>
        </rollingPolicy>
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <!--格式化输出：%d表示日期，%thread表示线程名，%-5level：级别从左显示5个字符宽度 %method 方法名  %L 行数 %msg：日志消息，%n是换行符-->
            <pattern> %d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{56}.%method:%L - %msg%n</pattern>
            <charset>utf-8</charset>
        </encoder>
        <!-- 此日志文件只记录debug级别的 -->
        <filter class="ch.qos.logback.classic.filter.LevelFilter">
            <level>DEBUG</level>
            <onMatch>ACCEPT</onMatch>
            <onMismatch>DENY </onMismatch>
        </filter>
    </appender>

    <!-- 不丢失日志.默认的,如果队列的80%已满,则会丢弃TRACT、DEBUG、INFO级别的日志 -->
    <appender name="file.async" class="ch.qos.logback.classic.AsyncAppender">
        <discardingThreshold>0</discardingThreshold>
        <queueSize>256</queueSize>
        <includeCallerData>true</includeCallerData>
        <appender-ref ref="file.all" />
    </appender>

    <!--  日志输出级别 -->
    <!-- TRACE\DEBUG\INFO\WARN\ERROR\FATAL\OFF -->
    <root level="INFO">
        <appender-ref ref="file.async"/>
        <appender-ref ref="console" />
        <appender-ref ref="file.error" />
        <appender-ref ref="file.info" />
        <appender-ref ref="file.debug" />
        <appender-ref ref="file.warn" />
    </root>

</configuration>
```


