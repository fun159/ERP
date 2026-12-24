package cn.weiyisoft.platform.domain.gen.dto.vo;

import lombok.Data;

@Data
public class GenFlag {
    // 是否生成后台控制层
    private String adminController = "true";

    // 是否生成前台控制层
    private String clientController = "true";

    // 是否生成后台页面
    private String adminPage = "true";

    // 是否生成服务层
    private String domain = "true";

    // 以弹框打开还是tab找开表单(dialog,tab)
    private String dialogOrTab = "dialog";

}
