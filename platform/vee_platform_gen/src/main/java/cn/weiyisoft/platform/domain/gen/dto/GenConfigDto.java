package cn.weiyisoft.platform.domain.gen.dto;

import cn.weiyisoft.platform.domain.gen.entity.GenConfig;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
* @author lai
* @date 2019-06-16
*/
@Data
@ApiModel
public class GenConfigDto implements Serializable {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "作者")
    private String author;

    @ApiModelProperty(value = "是否覆盖")
    private Boolean cover;

    @ApiModelProperty(value = "模块名称")
    private String moduleName;

    @ApiModelProperty(value = "至于哪个包下")
    private String pack;

    @ApiModelProperty(value = "前端代码生成的路径")
    private String path;

    private String apiPath;

    private String prefix;

    /**
    * 实体转dto
    *
    * @return
    */
    public GenConfig convertTo() {
        return  new GenConfigDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param genConfig
    * @return
    */
    public static GenConfigDto convertFrom(GenConfig genConfig) {

        GenConfigDto genConfigDto = new GenConfigDtoConvert().reverse().convert(genConfig);

        return genConfigDto;

    }


    private static class GenConfigDtoConvert extends  Converter<GenConfigDto, GenConfig> {


        @Override
        protected GenConfig doForward(GenConfigDto genConfigDto) {
            GenConfig genConfig = new GenConfig();
            BeanUtils.copyProperties(genConfigDto, genConfig);
            return genConfig;
        }

        @Override
        protected GenConfigDto doBackward(GenConfig genConfig) {
            GenConfigDto genConfigDto = new GenConfigDto();
            BeanUtils.copyProperties(genConfig, genConfigDto);
            return genConfigDto;
        }
    }
}