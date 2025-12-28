package tn.esprit.spring.stage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.stage.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
