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
public class TenantMenuDto implements Serializable {

    @ApiModelProperty(value = "租户菜单id")
    private Long id;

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
        return  new TenantMenuDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenantMenu
    * @return
    */
    public static TenantMenuDto convertFrom(TenantMenu tenantMenu) {

        TenantMenuDto tenantMenuDto = new TenantMenuDtoConvert().reverse().convert(tenantMenu);

        return tenantMenuDto;

    }


    private static class TenantMenuDtoConvert extends  Converter<TenantMenuDto, TenantMenu> {


        @Override
        protected TenantMenu doForward(TenantMenuDto tenantMenuDto) {
            TenantMenu tenantMenu = new TenantMenu();
            BeanUtils.copyProperties(tenantMenuDto, tenantMenu);
            return tenantMenu;
        }

        @Override
        protected TenantMenuDto doBackward(TenantMenu tenantMenu) {
            TenantMenuDto tenantMenuDto = new TenantMenuDto();
            BeanUtils.copyProperties(tenantMenu, tenantMenuDto);
            return tenantMenuDto;
        }
    }
}