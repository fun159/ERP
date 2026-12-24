package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.DictDetail;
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
public class DictDetailDto implements Serializable {

    private Long id;

    @ApiModelProperty(value = "字典标签")
    private String label;

    @ApiModelProperty(value = "字典值")
    private String value;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "字典id")
    private Long dictId;



    /**
     * 字典id
     */
    private String dictName;

    /**
    * 实体转dto
    *
    * @return
    */
    public DictDetail convertTo() {
        return  new DictDetailDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param dictDetail
    * @return
    */
    public static DictDetailDto convertFrom(DictDetail dictDetail) {

        DictDetailDto dictDetailDto = new DictDetailDtoConvert().reverse().convert(dictDetail);

        return dictDetailDto;

    }


    private static class DictDetailDtoConvert extends  Converter<DictDetailDto, DictDetail> {


        @Override
        protected DictDetail doForward(DictDetailDto dictDetailDto) {
            DictDetail dictDetail = new DictDetail();
            BeanUtils.copyProperties(dictDetailDto, dictDetail);
            return dictDetail;
        }

        @Override
        protected DictDetailDto doBackward(DictDetail dictDetail) {
            DictDetailDto dictDetailDto = new DictDetailDto();
            BeanUtils.copyProperties(dictDetail, dictDetailDto);
            return dictDetailDto;
        }
    }
}