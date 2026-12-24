package cn.weiyisoft.platform.domain.wms.dao;

import  cn.weiyisoft.platform.base.core.CommonMapper;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentDto;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentQueryDto;
import  cn.weiyisoft.platform.domain.wms.entity.Payment;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


/**
* @author lai
* @date 2020-03-06
*/
@Mapper
public interface PaymentMapper extends CommonMapper<Payment> {

    List<PaymentDto> list(PaymentQueryDto paymentQueryDto);

}