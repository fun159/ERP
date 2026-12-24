package de.jonashackt.springbootvuejs.repository;


import de.jonashackt.springbootvuejs.domain.FormData;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface FormDataRepository extends JpaSpecificationExecutor<FormData>, PagingAndSortingRepository<FormData, Long> {
}
