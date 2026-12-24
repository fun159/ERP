package cn.weiyisoft.platform.domain.sys.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentQueryDto;
import  cn.weiyisoft.platform.domain.sys.entity.Attachment;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-05-22
*/
@Mapper
public interface AttachmentMapper extends CommonMapper<Attachment> {

    List<AttachmentDto> list(AttachmentQueryDto attachmentQueryDto);


    @Delete("delete from sys_attachment where relate_id = #{relateId} and relate_type = #{relateType}")
    void deleteByRelateIdAndType(@Param("relateId") Long relateId, @Param("relateType") int relateType);


    @Select("select * from sys_attachment where relate_id = #{relateId} and relate_type = #{relateType}")
    List<AttachmentDto> findByRelateIdAndType(@Param("relateId") Long relateId, @Param("relateType") int relateType);




}