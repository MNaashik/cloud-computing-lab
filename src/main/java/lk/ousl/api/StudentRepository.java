package lk.ousl.api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for Student records stored in RDS PostgreSQL.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
