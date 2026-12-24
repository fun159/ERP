package cn.weiyisoft.platform.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.template.*;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.gen.dto.vo.ColumnInfo;
import cn.weiyisoft.platform.domain.gen.dto.vo.GenFlag;
import cn.weiyisoft.platform.domain.gen.entity.GenConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.time.LocalDate;
import java.util.*;

/**
 * 代码生成
 * @author jie
 * @date 2019-01-02
 */
@Slf4j
public class GenUtil {

    private static final String TIMESTAMP = "Timestamp";

    private static final String BIGDECIMAL = "BigDecimal";

    private static final String PK = "PRI";

    /**
     * 获取后端代码模板名称
     * @return
     * @param genFlag
     */
    public static List<String> getAdminTemplateNames(GenFlag genFlag) {
        List<String> templateNames = new ArrayList<>();
        if (Objects.equals(genFlag.getDomain(), "true")) {
            templateNames.add("Entity");
            templateNames.add("Dto");
            templateNames.add("Dao");
            templateNames.add("Mapper");
            templateNames.add("Service");
            templateNames.add("CreateOrUpdateDto");
            templateNames.add("QueryDto");
            templateNames.add("ServiceTest");
        }
//        templateNames.add("ServiceImpl");
//        templateNames.add("QueryService");
        if (Objects.equals(genFlag.getAdminController(), "true")) {
            templateNames.add("Controller");
        }
        if (Objects.equals(genFlag.getClientController(), "true")) {
            templateNames.add("ClientController");
        }
        templateNames.add("Sql");
        return templateNames;
    }

    /**
     * 获取前端代码模板名称
     * @return
     * @param genFlag
     */
    public static List<String> getFrontTemplateNames(GenFlag genFlag) {
        List<String> templateNames = new ArrayList<>();
        if (Objects.equals(genFlag.getAdminPage(), "true")) {
            templateNames.add("api");
            templateNames.add("index");
    //        templateNames.add("header");
    //        templateNames.add("edit");
            if (Objects.equals(genFlag.getDialogOrTab(), "dialog")) {
                templateNames.add("eForm");
            } else if (Objects.equals(genFlag.getDialogOrTab(), "tab")) {
                templateNames.add("info");
            }
        }
        return templateNames;
    }

    /**
     * 生成代码
     * @param columnInfos 表元数据
     * @param genConfig 生成代码的参数配置，如包路径，作者
     * @param genFlag
     */
    public static void generatorCode(List<ColumnInfo> columnInfos, GenConfig genConfig, String tableName, String tableNameCn, GenFlag genFlag) throws IOException {
        Map<String,Object> map = new HashMap();
        map.put("package",genConfig.getPack());
        map.put("moduleName",genConfig.getModuleName());
        map.put("author",genConfig.getAuthor());
        map.put("date", LocalDate.now().toString());
        map.put("tableName", tableName);
        String tableNameWihoutModule = tableName;
        if (StringUtils.isNotBlank(genConfig.getPrefix())) {
            tableNameWihoutModule = tableName.replaceFirst(String.join("", "(?i)", genConfig.getPrefix(), "_") , "");
        }
        String className = StringUtils.toCapitalizeCamelCase(tableNameWihoutModule);
        map.put("tableNameCn", StringUtils.isNoneBlank(tableNameCn) ? tableNameCn : StringUtils.toCamelCase(tableNameWihoutModule));
        map.put("className", className);
        map.put("changeClassName", StringUtils.toCamelCase(tableNameWihoutModule));
        map.put("upperClassName", className.toUpperCase());
        map.put("hasTimestamp", false);
        map.put("hasBigDecimal", false);
        map.put("hasDict", false);
        map.put("hasQuery", false);
        map.put("hasListImg", false);
        map.put("hasSingleImg", false);
        map.put("isDel", false);
        map.put("isPinyin", false);
        map.put("isDeptId", false);

        map.put("hasTenant", false);
        map.put("currentTime", DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));


        List<Map<String, Object>> columns = new ArrayList<>();
        List<Map<String, Object>> queryColumns = new ArrayList<>();
        List<Map<String, Object>> adminQueryColumns = new ArrayList<>();
        List<Map<String, Object>> sortColumns = new ArrayList<>();
        List<Map<String, Object>> dictColumns = new ArrayList<>();

        for (ColumnInfo column : columnInfos) {
            Map<String, Object> listMap = new HashMap<>();
            listMap.put("columnComment",column.getColumnComment());
            listMap.put("originColumnComment",column.getOriginColumnComment());
            listMap.put("columnKey",column.getColumnKey());
            listMap.put("formType",column.getFormType());


            String colType = ColUtil.cloToJava(column.getColumnType().toString());
            if(PK.equals(column.getColumnKey())){
                map.put("pkColumnType",colType);
            }
            if(TIMESTAMP.equals(colType)){
                map.put("hasTimestamp",true);
            }
            if(BIGDECIMAL.equals(colType)){
                map.put("hasBigDecimal",true);
            }
            listMap.put("columnType",colType);
            listMap.put("columnName",column.getColumnName());
            listMap.put("isNullable",column.getIsNullable());
            listMap.put("columnShow",column.getColumnShow());
            listMap.put("columnCheck",column.getColumnCheck());
            listMap.put("isFormShow",column.getIsFormShow());
            listMap.put("changeColumnName", StringUtils.toCamelCase(column.getColumnName().toString()));
            listMap.put("capitalColumnName", StringUtils.toCapitalizeCamelCase(column.getColumnName().toString()));
            if (Objects.equals(column.getFormType(), "7")) {
                map.put("hasListImg", true);
            }

            if (Objects.equals(column.getFormType(), "6")) {
                map.put("hasSingleImg", true);
            }

            if(!StringUtils.isBlank(column.getColumnQuery())){
                // 是否为模糊查询
                listMap.put("columnQuery",column.getColumnQuery());
                map.put("hasQuery",true);
                queryColumns.add(listMap);
            }

            // 所有字段都生成后台查询
            if (!Objects.equals(column.getColumnKey(), "PRI")
                    && !Objects.equals(column.getColumnName(), "update_time")
                    && !Objects.equals(column.getColumnName(), "create_user_name")
                    && !Objects.equals(column.getColumnName(), "update_user_name")
                    && !Objects.equals(column.getColumnName(), "tenant_id")) {
                //
                adminQueryColumns.add(listMap);
            }

            if (StringUtils.isNoneBlank(column.getDictName())) {
                listMap.put("dictName",column.getDictName());
                map.put("hasDict", true);
                dictColumns.add(listMap);
            }

            if(!StringUtils.isBlank(column.getColumnSort())){
                listMap.put("columnSort",column.getColumnSort());
                listMap.put("sortable", "1");
                map.put("hasSort", true);
                sortColumns.add(listMap);
            } else {
                listMap.put("sortable", "0");
            }

            if (Objects.equals(column.getColumnName(), "is_deleted")) {
                map.put("isDel", true);
            }

            if (Objects.equals(column.getColumnName(), "first_pinyin")) {
                map.put("isPinyin", true);
            }
            if (Objects.equals(column.getColumnName(), "dept_id")) {
                map.put("isDeptId", true);
            }

            if (Objects.equals(column.getColumnName(), "tenant_id")) {
                map.put("hasTenant", true);
            }
            columns.add(listMap);
        }
        map.put("columns",columns);
        map.put("queryColumns", queryColumns);
        map.put("adminQueryColumns", adminQueryColumns);
        map.put("sortColumns", sortColumns);
        map.put("dictColumns", dictColumns);
        map.put("dialogOrTab", genFlag.getDialogOrTab());
        TemplateEngine engine = TemplateUtil.createEngine(new TemplateConfig("template", TemplateConfig.ResourceMode.CLASSPATH));

        // 生成后端代码
        List<String> templates = getAdminTemplateNames(genFlag);
        for (String templateName : templates) {
            Template template = engine.getTemplate("generator/admin/"+templateName+".ftl");
            String filePath = getAdminFilePath(templateName, genConfig, className);

            File file = new File(filePath);

            // 如果非覆盖生成
            if(!genConfig.getCover()){
                if(FileUtil.exist(file)){
                    continue;
                }
            }
            // 生成代码
            genFile(file, template, map);
        }

        // 生成前端代码
        templates = getFrontTemplateNames(genFlag);
        for (String templateName : templates) {
            Template template = engine.getTemplate("generator/front/"+templateName+".ftl");
            String filePath = getFrontFilePath(templateName, genConfig, map.get("changeClassName").toString());

            File file = new File(filePath);

            // 如果非覆盖生成
            if(!genConfig.getCover()){
                if(FileUtil.exist(file)){
                    continue;
                }
            }
            // 生成代码
            genFile(file, template, map);
        }
    }

    /**
     * 定义后端文件路径以及名称
     */
    public static String getAdminFilePath(String templateName, GenConfig genConfig, String className) {
        String domainPath = genConfig.getDomainModel();
        String clientPath = genConfig.getClientApiModel();
        String adminPath = genConfig.getAdminApiModel();


        // domain下的文件夹
        String resourcePath = String.join(File.separator, domainPath, "src", "main", "resources");
        String packagePath = String.join(File.separator, domainPath, "src", "main", "java") + File.separator;
        String testPackagePath = String.join(File.separator, domainPath, "src", "test", "java", genConfig.getPack().replace(".", File.separator));



        String adminPackagePath = String.join(File.separator, adminPath, "src", "main", "java", genConfig.getPack().replace(".", File.separator));
        String sqlPath = String.join(File.separator, adminPath, "doc", "sql");
        String clientPackagePath = String.join(File.separator, clientPath, "src", "main", "java", genConfig.getPack().replace(".", File.separator));


        if (!ObjectUtils.isEmpty(genConfig.getPack())) {
            packagePath += genConfig.getPack().replace(".", File.separator);
        }

        if ("Entity".equals(templateName)) {
            return String.join(File.separator, packagePath, "domain", genConfig.getModuleName(), "entity", String.format("%s.java", className));
        }

        if ("Mapper".equals(templateName)) {
            return String.join(File.separator, resourcePath, "mapper", genConfig.getModuleName(), String.format("%sMapper.xml", className));
        }

        if ("Service".equals(templateName)) {
            return String.join(File.separator, packagePath, "domain", genConfig.getModuleName(), "service", String.format("%sService.java", className));
        }

        if ("ServiceTest".equals(templateName)) {
            return String.join(File.separator, testPackagePath,  genConfig.getModuleName(), "service", String.format("%sServiceTest.java", className));
        }

        if ("Dto".equals(templateName)) {
            return String.join(File.separator, packagePath, "domain", genConfig.getModuleName(), "dto", StrUtil.lowerFirst(className), String.format("%sDto.java", className));
        }
        if ("QueryDto".equals(templateName)) {
            return String.join(File.separator, packagePath, "domain", genConfig.getModuleName(), "dto", StrUtil.lowerFirst(className), String.format("%sQueryDto.java", className));
        }
        if ("CreateOrUpdateDto".equals(templateName)) {
            return String.join(File.separator, packagePath, "domain", genConfig.getModuleName(), "dto", StrUtil.lowerFirst(className), String.format("%sEditDto.java", className));
        }

        if ("Dao".equals(templateName)) {
            return String.join(File.separator, packagePath, "domain", genConfig.getModuleName(), "dao", String.format("%sMapper.java", className));
        }
        if ("Controller".equals(templateName)) {
            return String.join(File.separator, adminPackagePath, "rest", genConfig.getModuleName(), String.format("%sController.java", className));
        }
        if ("Sql".equals(templateName)) {
            return String.join(File.separator, sqlPath, String.format("%s.sql", className));
        }

        if ("ClientController".equals(templateName)) {
            return String.join(File.separator, clientPackagePath, "rest", genConfig.getModuleName(), String.format("%sController.java", className));
        }

        return null;
    }

    /**
     * 定义前端文件路径以及名称
     */
    public static String getFrontFilePath(String templateName, GenConfig genConfig, String changeClassName) {


        String srcPath = genConfig.getPath();

        if ("api".equals(templateName)) {
            return  String.join(File.separator, srcPath, "api", genConfig.getModuleName(), changeClassName + ".js");
        }
        if ("index".equals(templateName)) {
            return String.join(File.separator, srcPath, "views", genConfig.getModuleName(), changeClassName, "index.vue");
        }
        if ("eForm".equals(templateName)) {
            return String.join(File.separator, srcPath, "views", genConfig.getModuleName(), changeClassName, "form.vue");
        }
        if ("info".equals(templateName)) {
            return String.join(File.separator, srcPath, "views", genConfig.getModuleName(), changeClassName, "info.vue");
        }
        return null;
    }

    public static void genFile(File file,Template template,Map<String,Object> map) throws IOException {
        // 生成目标文件
        Writer writer = null;
        log.info(">>>>>路径>>>>{}", file.getAbsolutePath());

        try {
            FileUtil.touch(file);
            writer = new FileWriter(file);
            template.render(map, writer);
        } catch (TemplateException | IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    public static void main(String[] args){
//        System.out.println(FileUtil.exist("E:\\1.5.txt"));

        String s = "SYs_ffff".replaceFirst("(?i)sys_", "");
        log.info(">>>>{}",s);
    }

}
