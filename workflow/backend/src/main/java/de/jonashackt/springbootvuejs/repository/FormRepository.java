package de.jonashackt.springbootvuejs.repository;

import de.jonashackt.springbootvuejs.domain.FormBean;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface FormRepository extends JpaSpecificationExecutor<FormBean>, PagingAndSortingRepository<FormBean, Long> {

}
