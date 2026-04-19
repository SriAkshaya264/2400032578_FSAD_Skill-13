package klu.SKILL_13;

import org.springframework.data.jpa.repository.JpaRepository;
import klu.SKILL_13.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}