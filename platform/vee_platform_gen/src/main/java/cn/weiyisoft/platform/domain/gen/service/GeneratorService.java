package cn.weiyisoft.platform.domain.gen.service;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.PageUtil;
import cn.weiyisoft.platform.domain.gen.dto.vo.ColumnInfo;
import cn.weiyisoft.platform.domain.gen.dto.vo.GenFlag;
import cn.weiyisoft.platform.domain.gen.dto.vo.TableInfo;
import cn.weiyisoft.platform.domain.gen.entity.GenConfig;
import cn.weiyisoft.platform.utils.GenUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author jie
 * @date 2019-01-02
 */
@Service
public class GeneratorService{

    @PersistenceContext
    private EntityManager em;

    public Object getTables(String name, int[] startEnd) {
        StringBuilder sql = new StringBuilder("select table_name tableName,create_time createTime from information_schema.tables where table_schema = (select database()) ");
        if(!ObjectUtils.isEmpty(name)){
            sql.append(" and table_name like '%"+name+"%' ");
        }
        sql.append(" order by CREATE_TIME desc");
        Query query = em.createNativeQuery(sql.toString());
        query.setFirstResult(startEnd[0]);
        query.setMaxResults(startEnd[1]);

        System.out.println(sql.toString());
        List<Object[]> result = query.getResultList();
        List<TableInfo> tableInfos = new ArrayList<>();
        for (Object[] obj : result) {
            tableInfos.add(new TableInfo(obj[0],obj[1]));
        }
        String totalSql = "SELECT COUNT(*) from information_schema.tables where table_schema = (select database())";
        if(!ObjectUtils.isEmpty(name)){
            totalSql += " and table_name like '%" + name + "%' ";
        }
        Query query1 = em.createNativeQuery(totalSql);
        Object totalElements = query1.getSingleResult();
        em.close();
        return PageUtil.toPage(tableInfos,totalElements);
    }

    public Object getColumns(String name) {
        StringBuilder sql = new StringBuilder("select column_name, is_nullable, data_type, column_comment, column_key from information_schema.columns where ");
        if(!ObjectUtils.isEmpty(name)){
            sql.append("table_name = '"+name+"' ");
        }
        sql.append("and table_schema = (select database()) order by ordinal_position");
        Query query = em.createNativeQuery(sql.toString());
        List<Object[]> result = query.getResultList();
        List<ColumnInfo> columnInfos = new ArrayList<>();
        for (Object[] obj : result) {

            // id 不需要展示在列表中
            String columnName = (String) obj[0];
            String isListShow = "true";
            String isFormShow = "true";
            if ("id".equalsIgnoreCase(columnName)
                    || "update_time".equalsIgnoreCase(columnName)
                    || "update_user_name".equalsIgnoreCase(columnName)
                    || "create_user_name".equalsIgnoreCase(columnName)
                    || "tenant_id".equalsIgnoreCase(columnName)
                    || "is_deleted".equalsIgnoreCase(columnName)
                    || "first_pinyin".equalsIgnoreCase(columnName)
                    || "dept_id".equalsIgnoreCase(columnName)
                    || "full_pinyin".equalsIgnoreCase(columnName)) {

                isListShow = "false";
                isFormShow = "false";
            }


            ColumnInfo columnInfo = new ColumnInfo(obj[0], obj[1], obj[2], obj[3], obj[3], obj[4], null, isListShow, null, "false", "1", "", isFormShow);
            String dataType = (String) obj[2];

            if (Objects.equals(dataType, "int")
                    || Objects.equals(dataType, "bigint")) {
                columnInfo.setFormType("2");
            } else if (Objects.equals(dataType, "datetime")
                    || Objects.equals(dataType, "timestamp")) {
                columnInfo.setFormType("4");
            }  else if (Objects.equals(dataType, "decimal")) {
                columnInfo.setFormType("3");
            }


            columnInfos.add(columnInfo);
        }
        em.close();
        return PageUtil.toPage(columnInfos, columnInfos.size());
    }


    public String getTableComment(String tableName) {
        StringBuffer sql = new StringBuffer("SELECT TABLE_COMMENT FROM information_schema.TABLES WHERE table_schema=(select database()) ");
        sql.append(String.format(" and TABLE_NAME = '%s' ", tableName));

        Query query = em.createNativeQuery(sql.toString());
        List<String> result = query.getResultList();

        if (!CollectionUtils.isEmpty(result)) {
            return result.get(0);
        }
        em.close();

        return "";
    }

    public void generator(List<ColumnInfo> columnInfos, GenConfig genConfig, String tableName, GenFlag genFlag) {
        if(genConfig.getId() == null){
            throw new BusException("请先配置生成器");
        }
        try {
            String tableComment = this.getTableComment(tableName);
            GenUtil.generatorCode(columnInfos, genConfig, tableName, tableComment, genFlag);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
