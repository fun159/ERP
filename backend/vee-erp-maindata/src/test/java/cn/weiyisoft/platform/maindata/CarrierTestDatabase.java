package cn.weiyisoft.platform.maindata;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dao.CarrierMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInterceptor;
import org.apache.ibatis.builder.xml.XMLMapperBuilder;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.transaction.SpringManagedTransactionFactory;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import tk.mybatis.mapper.mapperhelper.MapperHelper;

import java.io.InputStream;
import java.sql.Statement;
import java.util.Properties;

/** 每个用例使用独立的内存数据库，共用生产 Mapper 和 Spring 事务连接。 */
public final class CarrierTestDatabase implements AutoCloseable {
    public final SingleConnectionDataSource db = new SingleConnectionDataSource("jdbc:h2:mem:;MODE=MySQL", "sa", "", true);
    public final CarrierMapper mapper;

    public CarrierTestDatabase() throws Exception {
        Configuration config = new Configuration(new Environment("test", new SpringManagedTransactionFactory(), db));
        config.setMapUnderscoreToCamelCase(true);
        PageInterceptor pages = new PageInterceptor();
        Properties properties = new Properties();
        properties.setProperty("helperDialect", "mysql");
        pages.setProperties(properties);
        config.addInterceptor(pages);

        String path = "mapper/maindata/CarrierMapper.xml";
        try (InputStream xml = Resources.getResourceAsStream(path)) {
            new XMLMapperBuilder(xml, config, path, config.getSqlFragments()).parse();
        }
        MapperHelper helper = new MapperHelper();
        helper.registerMapper(CommonMapper.class);
        helper.processConfiguration(config);
        SqlSessionTemplate session = new SqlSessionTemplate(new SqlSessionFactoryBuilder().build(config));
        mapper = session.getMapper(CarrierMapper.class);
        try (Statement sql = db.getConnection().createStatement()) {
            sql.execute("CREATE TABLE maindata_carrier (id BIGINT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(128) NOT NULL, contact_people VARCHAR(128), phone VARCHAR(50), "
                    + "weixin VARCHAR(128), email VARCHAR(128), address VARCHAR(512), status TINYINT DEFAULT 1, "
                    + "remark VARCHAR(128), sort_by INT DEFAULT 99, is_deleted TINYINT DEFAULT 0, "
                    + "first_pinyin VARCHAR(128), full_pinyin VARCHAR(255), create_time DATETIME, "
                    + "update_time TIMESTAMP, create_user_name VARCHAR(50), update_user_name VARCHAR(50), "
                    + "tenant_id BIGINT NOT NULL, dept_id VARCHAR(128))");
            sql.execute("INSERT INTO maindata_carrier "
                    + "(id, tenant_id, name, contact_people, phone, first_pinyin, full_pinyin, status, is_deleted) VALUES "
                    + "(1, 1, '顺达物流', '张伟', '010-00000001', 'sdwl', 'shundawuliu', 0, 0), "
                    + "(2, 1, '中联快运', '李明', '010-00000002', 'zlky', 'zhongliankuaiyun', 1, 0), "
                    + "(3, 2, '顺达物流', '张伟', '010-00000001', 'sdwl', 'shundawuliu', 0, 0), "
                    + "(4, 1, '顺达物流', '张伟', '010-00000001', 'sdwl', 'shundawuliu', 0, 1)");
        }
    }

    @Override
    public void close() {
        PageHelper.clearPage();
        db.destroy();
    }
}
