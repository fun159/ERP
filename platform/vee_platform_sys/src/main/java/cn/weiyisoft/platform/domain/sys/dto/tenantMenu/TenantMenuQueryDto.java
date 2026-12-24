package cn.weiyisoft.platform.domain.sys.dto.tenantMenu;

import cn.weiyisoft.platform.domain.sys.entity.TenantMenu;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
* @author lai
* @date 2020-04-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class TenantMenuQueryDto implements Serializable {


    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "菜单id")
    private Long menuId;

    /**
    * 实体转dto
    *
    * @return
    */
    public TenantMenu convertTo() {
        return  new TenantMenuQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenantMenu
    * @return
    */
    public static TenantMenuQueryDto convertFrom(TenantMenu tenantMenu) {

        TenantMenuQueryDto tenantMenuQueryDto = new TenantMenuQueryDtoConvert().reverse().convert(tenantMenu);

        return tenantMenuQueryDto;

    }


    private static class TenantMenuQueryDtoConvert extends  Converter<TenantMenuQueryDto, TenantMenu> {


        @Override
        protected TenantMenu doForward(TenantMenuQueryDto tenantMenuQueryDto) {
            TenantMenu tenantMenu = new TenantMenu();
            BeanUtils.copyProperties(tenantMenuQueryDto, tenantMenu);
            return tenantMenu;
        }

        @Override
        protected TenantMenuQueryDto doBackward(TenantMenu tenantMenu) {
            TenantMenuQueryDto tenantMenuQueryDto = new TenantMenuQueryDto();
            BeanUtils.copyProperties(tenantMenu, tenantMenuQueryDto);
            return tenantMenuQueryDto;
        }
    }
}