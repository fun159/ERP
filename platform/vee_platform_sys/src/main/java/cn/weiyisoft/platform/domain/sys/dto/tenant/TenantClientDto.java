package cn.weiyisoft.platform.domain.sys.dto.tenant;

import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
* @author lai
* @date 2020-02-17
*/
@Data
@ApiModel
public class TenantClientDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "公司logo")
    private String logo;

    @ApiModelProperty(value = "行业id")
    private Long industryId;

    @ApiModelProperty(value = "行业名称")
    private String industryName;

    @ApiModelProperty(value = "地址")
    private String address;



    /**
    * 实体转dto
    *
    * @return
    */
    public Tenant convertTo() {
        return  new TenantClientDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenant
    * @return
    */
    public static TenantClientDto convertFrom(Tenant tenant) {

        TenantClientDto tenantClientDto = new TenantClientDtoConvert().reverse().convert(tenant);

        return tenantClientDto;

    }


    private static class TenantClientDtoConvert extends  Converter<TenantClientDto, Tenant> {


        @Override
        protected Tenant doForward(TenantClientDto tenantClientDto) {
            Tenant tenant = new Tenant();
            BeanUtils.copyProperties(tenantClientDto, tenant);
            return tenant;
        }

        @Override
        protected TenantClientDto doBackward(Tenant tenant) {
            TenantClientDto tenantClientDto = new TenantClientDto();
            BeanUtils.copyProperties(tenant, tenantClientDto);
            return tenantClientDto;
        }
    }
}