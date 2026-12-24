package cn.weiyisoft.platform.base.util;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.poi.excel.BigExcelWriter;
import cn.weiyisoft.platform.base.core.excel.ExportXlsVo;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import cn.weiyisoft.platform.base.exception.BusException;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.util.ReflectionUtils;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
public class ExcelUtil {
    private static void copyProperties(Excel source, ExcelExportEntity target) {
        target.setDatabaseFormat(source.databaseFormat());
        target.setFormat(source.format());
        target.setTimezone(source.timezone());
        target.setNumFormat(source.numFormat());
        target.setSuffix(source.suffix());
        target.setWrap(source.isWrap());
        target.setMergeRely(source.mergeRely());
        target.setMergeVertical(source.mergeVertical());
        target.setName(source.name());
        target.setGroupName(source.groupName());
        target.setNeedMerge(source.needMerge());
        target.setOrderNum(Integer.parseInt(source.orderNum()));
        target.setReplace(source.replace());
        target.setDict(source.dict());
        target.setType(source.type());
        target.setWidth(source.width());
        target.setStatistics(source.isStatistics());
        target.setHyperlink(source.isHyperlink());
        target.setFixedIndex(source.fixedIndex());
        target.setColumnHidden(source.isColumnHidden());
        target.setEnumExportField(source.enumExportField());
        target.setExportImageType(source.imageType());
        target.setHeight(source.height());

    }


    public static  <T> void exportExcel(HttpServletResponse response, ExportXlsVo exportXlsVo, List<T> dataList, Class<T> clz, String title, String sheetName) throws IOException {
        // 需要导出的数据
        List<Map> dataSet = dataList.stream().map(BeanMap::create).collect(Collectors.toList());

        // 需要导出字段样式定义
        List<ExcelExportEntity> beanList = Lists.newArrayList();
        ExcelExportEntity xh = new ExcelExportEntity("序号","nu",30);
        xh.setFormat("isAddIndex");
        beanList.add(xh);


        beanList.addAll(exportXlsVo.getExportfield().stream().map(item -> genExcelExportEntity(clz, item)).collect(Collectors.toList()));

        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(title, sheetName), beanList, dataSet);
        ServletOutputStream out = response.getOutputStream();
        workbook.write(out);
        out.flush();
    }

    /**
     * 生成ExcelExportEntity对象
     *
     * @param clz
     * @param exportFieldMap
     * @param <T>
     * @return
     */
    private static <T> ExcelExportEntity genExcelExportEntity(Class<T> clz, Map<String, String> exportFieldMap) {
        String label = exportFieldMap.get("key"); // 列表头
        String fieldName = exportFieldMap.get("value");  // 列对应的字段

        Field field = ReflectionUtils.findField(clz, fieldName);
        if (Objects.isNull(field)) {

            log.error("需要导出的字段:{}", fieldName);
            throw new BusException(ResultCode.PARAM_INVALID, "需要导出的字段不存在");
        }

        ExcelExportEntity excelExportEntity = new ExcelExportEntity(label, fieldName);


        Excel[] excels = field.getAnnotationsByType(Excel.class);
        if (Objects.nonNull(excels) && excels.length > 0) {
            Excel excel = excels[0];
            ExcelUtil.copyProperties(excel, excelExportEntity);
        }
        return excelExportEntity;
    }

    public static void main(String[] args) {
        String s1 = "http://localhost:8830/img\\pic93373703931.JPG";
        String s = s1.replaceAll("\\\\", "/");
        log.info(">>>>>>{}，{}", s, s1);

    }


    /**
     * 导出excel
     */
    public static void downloadExcel(List<Map<String, Object>> list, HttpServletResponse response) throws IOException {
        String tempPath =System.getProperty("java.io.tmpdir") + IdUtil.fastSimpleUUID() + ".xlsx";
        File file = new File(tempPath);
        BigExcelWriter writer= cn.hutool.poi.excel.ExcelUtil.getBigWriter(file);
        // 一次性写出内容，使用默认样式，强制输出标题
        writer.write(list, true);
        //response为HttpServletResponse对象
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        //test.xls是弹出下载对话框的文件名，不能为中文，中文请自行编码
        response.setHeader("Content-Disposition","attachment;filename=file.xlsx");
        ServletOutputStream out=response.getOutputStream();
        // 终止后删除临时文件
        file.deleteOnExit();
        writer.flush(out, true);
        //此处记得关闭输出Servlet流
        IoUtil.close(out);
    }
}
