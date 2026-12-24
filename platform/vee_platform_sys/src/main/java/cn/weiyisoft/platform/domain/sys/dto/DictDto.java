package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.Dict;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
* @author lai
* @date 2019-06-14
*/
@Data
@ApiModel
public class DictDto implements Serializable {

    private Long id;

    @ApiModelProperty(value = "字典名称")
    private String name;

    @ApiModelProperty(value = "描述")
    private String remark;


    /**
    * 实体转dto
    *
    * @return
    */
    public Dict convertTo() {
        return  new DictDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param dict
    * @return
    */
    public static DictDto convertFrom(Dict dict) {

        DictDto dictDto = new DictDtoConvert().reverse().convert(dict);

        return dictDto;

    }


    private static class DictDtoConvert extends  Converter<DictDto, Dict> {


        @Override
        protected Dict doForward(DictDto dictDto) {
            Dict dict = new Dict();
            BeanUtils.copyProperties(dictDto, dict);
            return dict;
        }

        @Override
        protected DictDto doBackward(Dict dict) {
            DictDto dictDto = new DictDto();
            BeanUtils.copyProperties(dict, dictDto);
            return dictDto;
        }
    }
}