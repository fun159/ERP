package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.AdminLog;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
* @author lai
* @date 2019-06-25
*/
@Data
@ApiModel
public class AdminLogDto implements Serializable {

    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private String description;

    private String exceptionDetail;

    private String logType;

    private String method;

    private String params;

    private String requestIp;

    private Long time;

    private String userName;

    private String createUserName;

    private Long tenantId;


    /**
    * 实体转dto
    *
    * @return
    */
    public AdminLog convertTo() {
        return  new AdminLogDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param adminLog
    * @return
    */
    public static AdminLogDto convertFrom(AdminLog adminLog) {

        AdminLogDto adminLogDto = new AdminLogDtoConvert().reverse().convert(adminLog);

        return adminLogDto;

    }


    private static class AdminLogDtoConvert extends  Converter<AdminLogDto, AdminLog> {


        @Override
        protected AdminLog doForward(AdminLogDto adminLogDto) {
            AdminLog adminLog = new AdminLog();
            BeanUtils.copyProperties(adminLogDto, adminLog);
            return adminLog;
        }

        @Override
        protected AdminLogDto doBackward(AdminLog adminLog) {
            AdminLogDto adminLogDto = new AdminLogDto();
            adminLogDto.setUserName(adminLog.getCreateUserName());
            BeanUtils.copyProperties(adminLog, adminLogDto);
            return adminLogDto;
        }
    }
}