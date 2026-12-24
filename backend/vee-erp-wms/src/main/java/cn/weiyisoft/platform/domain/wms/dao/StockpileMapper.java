package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.report.StockReportDto;
import cn.weiyisoft.platform.domain.wms.dto.report.StockReportTopDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockBySpuDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockpileDto;
import cn.weiyisoft.platform.domain.wms.dto.stockpile.StockpileQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
* @author lai
* @date 2020-02-26
*/
@Mapper
public interface StockpileMapper extends CommonMapper<Stockpile> {

    List<StockpileDto> list(StockpileQueryDto stockpileQueryDto);

    @Select("select * from wms_stockpile where storehouse_id = #{storehouseId} and sku_sn = #{skuSn}")
    Stockpile findByStorehouseIdAndSkuSn(@Param("storehouseId") Long storehouseId, @Param("skuSn") String skuSn);

    @Update("update wms_stockpile set stock = #{newStock} where id = #{id} and stock= #{oldStock}")
    int changeStock(@Param("id") Long id, @Param("newStock") BigDecimal newStock, @Param("oldStock") BigDecimal oldStock);

    @Select("select * from wms_stockpile where sku_sn = #{skuSn} order by stock desc")
    List<Stockpile> findBySkuSn(@Param("skuSn") String skuSn);

    StockReportDto stockReport(@Param("tenantId") Long tenantId);

    List<StockReportTopDto> topCost(@Param("tenantId") Long tenantId);

    List<StockBySpuDto> searchBySpu(Map<String, Object> parameters);


    void updateSpuInfo(@Param("skuSnSet") Set<String> skuSnSet);


    @Update("update wms_stockpile set storehouse_name = #{storehouseName} where  storehouse_id = #{storehouseId} ")
    void updateStorehouse(@Param("storehouseId") Long storehouseId,  @Param("storehouseName") String storehouseName);




}