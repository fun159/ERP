package cn.weiyisoft.platform.domain.maindata.service;

import cn.hutool.core.util.PinyinUtil;
import cn.hutool.core.util.StrUtil;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.maindata.dao.CarrierMapper;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Carrier;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 承运商档案。管理端应调用带 UserSession 的方法，通用父类的按 ID 操作不含租户条件。
 */
@Service
@Transactional
public class CarrierService extends AbstractService<Carrier> {

    private static final Pattern SORT = Pattern.compile(
            "(?:t\\.)?(id|name|contact_people|phone|address|status|sort_by|create_time|update_time) (asc|desc)");
    private static final String NOT_FOUND = "承运商不存在或已删除";

    private final CarrierMapper mapper;
    private final Validator validator;

    public CarrierService(CarrierMapper mapper, Validator validator) {
        this.mapper = mapper;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<CarrierDto> list(CarrierQueryDto query, PageParameter page, UserSession user) {
        Long tenantId = requireTenant(user);
        if (page == null || page.getPage() == null || page.getSize() == null) {
            throw new BusException("请提供页码和每页条数");
        }
        validate(page);
        CarrierQueryDto scoped = (query == null ? CarrierQueryDto.builder() : query.toBuilder())
                .tenantId(tenantId).build();
        String orderBy = orderBy(page.getSort());
        PageHelper.startPage(page.getPage(), page.getSize()).setOrderBy(orderBy);
        return mapper.list(scoped);
    }

    @Transactional(readOnly = true)
    public CarrierDto findById(Long id, UserSession user) {
        Carrier carrier = mapper.findByIdForTenant(id, requireTenant(user));
        if (carrier == null) {
            throw new BusException(NOT_FOUND);
        }
        return CarrierDto.convertFrom(carrier);
    }

    public int save(CarrierEditDto form, UserSession user) {
        Long tenantId = requireTenant(user);
        Carrier carrier = toCarrier(form);
        if (carrier.getId() != null) {
            throw new BusException("新增承运商时不能指定ID");
        }
        carrier.setTenantId(tenantId);
        if (user.getDeptId() != null) {
            carrier.setDeptId(user.getDeptId().toString());
        }
        carrier.setCreateUserName(user.getUserName());
        carrier.setCreateTime(new Timestamp(System.currentTimeMillis()));
        return mapper.insertSelective(carrier);
    }

    public int update(CarrierEditDto form, UserSession user) {
        Long tenantId = requireTenant(user);
        Carrier carrier = toCarrier(form);
        if (carrier.getId() == null) {
            throw new BusException("修改承运商时必须指定ID");
        }
        carrier.setUpdateUserName(user.getUserName());
        int updated = mapper.updateForTenant(carrier, tenantId);
        if (updated == 0) {
            throw new BusException(NOT_FOUND);
        }
        return updated;
    }

    public int logicalDeleteById(Long id, UserSession user) {
        return logicalDeleteByIds(Collections.singletonList(id), user);
    }

    public int logicalDeleteByIds(List<Long> ids, UserSession user) {
        Long tenantId = requireTenant(user);
        if (ids == null || ids.isEmpty()) {
            throw new BusException("请选择要删除的承运商");
        }
        Set<Long> unique = new LinkedHashSet<>(ids);
        if (unique.contains(null)) {
            throw new BusException("承运商ID不能为空");
        }
        int count = mapper.logicalDeleteByIdsForTenant(new ArrayList<>(unique), tenantId, user.getUserName());
        // 缺失、已删除或属于其他租户的 ID 均不能导致部分删除。
        if (count != unique.size()) {
            throw new BusException("部分承运商不存在或已删除，本次删除已取消");
        }
        return count;
    }

    private Long requireTenant(UserSession user) {
        if (user == null || user.getTenantId() == null || StringUtils.isBlank(user.getUserName())) {
            throw new BusException("登录信息不完整，请重新登录");
        }
        return user.getTenantId();
    }

    private void validate(Object input) {
        Set<ConstraintViolation<Object>> violations = validator.validate(input);
        if (!violations.isEmpty()) {
            throw new BusException(violations.iterator().next().getMessage());
        }
    }

    private Carrier toCarrier(CarrierEditDto form) {
        if (form == null) {
            throw new BusException("承运商信息不能为空");
        }
        validate(form);
        Carrier carrier = form.convertTo();
        String name = carrier.getName().trim();
        carrier.setName(name);
        carrier.setFirstPinyin(PinyinUtil.getAllFirstLetter(name).toLowerCase(Locale.ROOT));
        // 中文名称的全拼可能超过列宽，仅限制检索辅助字段，保留完整名称。
        carrier.setFullPinyin(StringUtils.left(PinyinUtil.getPinYin(name).toLowerCase(Locale.ROOT), 255));
        return carrier;
    }

    private String orderBy(String sort) {
        if (StringUtils.isBlank(sort)) {
            return "t.id desc";
        }
        String[] parts = sort.trim().split("\\s+", 2);
        if (parts.length != 2) {
            throw new BusException("不支持的承运商排序方式");
        }
        String order = StrUtil.toUnderlineCase(parts[0]) + " " + parts[1].toLowerCase(Locale.ROOT);
        Matcher match = SORT.matcher(order);
        if (!match.matches()) {
            throw new BusException("不支持的承运商排序方式");
        }
        // 相同排序值按主键确定先后，避免翻页时顺序漂移。
        return "id".equals(match.group(1)) ? order : order + ", t.id desc";
    }
}
