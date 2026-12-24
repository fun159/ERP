package de.jonashackt.springbootvuejs.repository;

import de.jonashackt.springbootvuejs.domain.FileBean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRepository extends JpaRepository<FileBean, String> {
}
