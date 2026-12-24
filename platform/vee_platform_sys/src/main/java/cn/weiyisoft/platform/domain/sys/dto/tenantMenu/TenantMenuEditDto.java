package cn.weiyisoft.platform.domain.sys.dto.tenantMenu;

import cn.weiyisoft.platform.domain.sys.entity.TenantMenu;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
* @author lai
* @date 2020-04-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class TenantMenuEditDto implements Serializable {
    @NotNull(message = "租房id不允许为空")
    @ApiModelProperty(value = "租户id", required = true)
    private Long tenantId;

    @NotNull(message = "菜单id列表不允许为空")
    @ApiModelProperty(value = "菜单id列表")
    private List<Long> menuIds = Lists.newArrayList();



    /**
    * 实体转dto
    *
    * @return
    */
    public TenantMenu convertTo() {
        return  new TenantMenuEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param tenantMenu
    * @return
    */
    public static TenantMenuEditDto convertFrom(TenantMenu tenantMenu) {

        TenantMenuEditDto tenantMenuEditDto = new TenantMenuEditDtoConvert().reverse().convert(tenantMenu);

        return tenantMenuEditDto;

    }


    private static class TenantMenuEditDtoConvert extends  Converter<TenantMenuEditDto, TenantMenu> {


        @Override
        protected TenantMenu doForward(TenantMenuEditDto tenantMenuEditDto) {
            TenantMenu tenantMenu = new TenantMenu();
            BeanUtils.copyProperties(tenantMenuEditDto, tenantMenu);
            return tenantMenu;
        }

        @Override
        protected TenantMenuEditDto doBackward(TenantMenu tenantMenu) {
            TenantMenuEditDto tenantMenuEditDto = new TenantMenuEditDto();
            BeanUtils.copyProperties(tenantMenu, tenantMenuEditDto);
            return tenantMenuEditDto;
        }
    }
}