package de.jonashackt.springbootvuejs.service;

import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.domain.FormBean;
import de.jonashackt.springbootvuejs.repository.FormRepository;
import de.jonashackt.springbootvuejs.utils.CustomPage;
import io.micrometer.core.instrument.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomFormService {
    @Autowired
    private FormRepository formRepository;

    public R<Page> queryForm(long tenantId, String name, String description, Pageable pageable) {
        return R.success(CustomPage.buildFrom(formRepository.findAll((Specification<FormBean>) (root, criteriaQuery, criteriaBuilder) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(criteriaBuilder.equal(root.get("tenantId"), tenantId));
            if (StringUtils.isNotEmpty(name)) {
                list.add(criteriaBuilder.like(root.get("name").as(String.class), "%" + name + "%"));
            }
            if (StringUtils.isNotEmpty(description)) {
                list.add(criteriaBuilder.like(root.get("description").as(String.class), "%" + description + "%"));
            }
            Predicate[] p = new Predicate[list.size()];
            return criteriaBuilder.and(list.toArray(p));
        }, pageable)));
    }

    @Transactional
    public R<FormBean> saveForm(FormBean formBean) {
        formRepository.save(formBean);
        return R.success(formBean);
    }

    @Transactional
    public R<String> deleteForm(long formId) {
        formRepository.deleteById(formId);
        return R.success("success");
    }

    @Transactional
    public R<String> deleteForm(Long[] formIds) {
        if (formIds != null) {
            for (Long formId : formIds) {
                deleteForm(formId);
            }
        }
        return R.success("success");
    }

    public R<FormBean> getForm(long formId) {
        Optional<FormBean> formBean = formRepository.findById(formId);
        return formBean.map(R::success).orElseGet(() -> R.fail("form " + formId + "not found"));
    }
}
