package cn.weiyisoft.platform.base.core.excel;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * QQ:1193447180
 * email:1193447180@qq.com
 * author: 惠滋钦
 * create: 2019-07-25 08:48
 * program: platform-system
 * description: 导出excel
 */
@Data
public class ExportXlsVo {
    /**
     * 是否全部数据
     */
    private Boolean isall;
    /**
     * 查询条件
     */
    private Map<String, String> params;

    /**
     * 导出字段
     */
    private List<Map<String, String>> exportfield;

}
