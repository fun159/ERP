package de.jonashackt.springbootvuejs.service;

import com.github.pagehelper.PageRowBounds;
import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.domain.FormData;
import de.jonashackt.springbootvuejs.repository.FormDataRepository;
import de.jonashackt.springbootvuejs.repository.FormRepository;
import de.jonashackt.springbootvuejs.utils.CustomPage;
import de.jonashackt.springbootvuejs.utils.FormDataQueryBuilder;
import org.apache.ibatis.session.RowBounds;
import org.apache.ibatis.session.SqlSession;
import org.omg.CORBA.OBJ_ADAPTER;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Predicate;
import java.util.*;

@Service
public class CustomFormDataService {
    @Autowired
    private FormDataRepository formDataRepository;
    @Autowired
    private FormRepository formRepository;

    @Autowired
    private SqlSession sqlSession;

    public R<Page> queryForm(long tenantId, long formId, Map<String, String> filters, Pageable pageable) {
        String filterSQL = FormDataQueryBuilder.buildSQL(filters);
        Map<String, Object> params = new HashMap<>();
        params.put("tenantId", tenantId);
        params.put("formId", formId);
        params.put("filter", filterSQL);
        params.put("orderBy", " id desc");
        PageRowBounds rowBounds = new PageRowBounds(Math.toIntExact(pageable.getOffset()), pageable.getPageSize());
        List<FormData> list = sqlSession.selectList("de.jonashackt.springbootvuejs.service.queryFormData", params, rowBounds);
        Page<FormData> result = new PageImpl<>(list, pageable, Optional.ofNullable(rowBounds.getTotal()).orElse(0L));
        return R.success(CustomPage.buildFrom(result));
    }

    public R<Page> queryForm(long tenantId, long formId, Pageable pageable) {
        return R.success(CustomPage.buildFrom(formDataRepository.findAll((Specification<FormData>) (root, criteriaQuery, criteriaBuilder) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(criteriaBuilder.equal(root.get("tenantId"), tenantId));
            list.add(criteriaBuilder.equal(root.get("formId"), formId));
            Predicate[] p = new Predicate[list.size()];
            return criteriaBuilder.and(list.toArray(p));
        }, pageable)));
    }

    @Transactional
    public R<FormData> saveFormData(FormData formData) {
        formRepository.findById(formData.getFormId()).ifPresent(f -> formData.setTenantId(f.getTenantId()));
        FormData response = formDataRepository.save(formData);
        return R.success(response);
    }

    @Transactional
    public R<String> deleteFormData(long formDataId) {
        formDataRepository.deleteById(formDataId);
        return R.success("success");
    }

    @Transactional
    public R<String> deleteFormData(Long[] formDataIds) {
        if (formDataIds != null) {
            for (Long formDataId : formDataIds) {
                deleteFormData(formDataId);
            }
        }
        return R.success("success");
    }

    public R<FormData> getFormData(long formDataId) {
        Optional<FormData> formData = formDataRepository.findById(formDataId);
        return formData.map(R::success).orElseGet(() -> R.fail("form " + formDataId + "not found"));
    }
}
