package cn.weiyisoft.platform.domain.maindata.dao;

import cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Carrier;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 租户 ID 由服务端从会话取得。按 ID 读写时使用下面带租户条件的方法。
 */
@Mapper
public interface CarrierMapper extends CommonMapper<Carrier> {

    List<CarrierDto> list(CarrierQueryDto query);

    Carrier findByIdForTenant(@Param("id") Long id, @Param("tenantId") Long tenantId);

    int updateForTenant(@Param("carrier") Carrier carrier, @Param("tenantId") Long tenantId);

    // 单条删除也传入列表，返回实际删除的记录数。
    int logicalDeleteByIdsForTenant(@Param("ids") List<Long> ids,
                                    @Param("tenantId") Long tenantId,
                                    @Param("updateUserName") String updateUserName);
}
