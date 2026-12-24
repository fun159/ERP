package cn.weiyisoft.platform.domain.wms.service;

import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentDto;
import cn.weiyisoft.platform.domain.wms.dto.payment.PaymentQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Payment;
import cn.weiyisoft.platform.domain.wms.dao.PaymentMapper;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2020-03-06
*/
@Slf4j
@Service
@Transactional
public class PaymentService extends AbstractService<Payment> {
    @Autowired
    private PaymentMapper paymentMapper;

    @Transactional(readOnly = true)
    public List<PaymentDto> list(PaymentQueryDto paymentQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.paymentMapper.list(paymentQueryDto);
    }

    @Transactional(readOnly = true)
    public List<PaymentDto> list(PaymentQueryDto paymentQueryDto) {
        return this.paymentMapper.list(paymentQueryDto);
    }

    @Transactional(readOnly = true)
    public PaymentDto paymentInfo(Long id) {
        Payment payment = this.findById(id);
        return PaymentDto.convertFrom(payment);
    }

}