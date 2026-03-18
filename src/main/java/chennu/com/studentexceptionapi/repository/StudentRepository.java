package chennu.com.studentexceptionapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import chennu.com.studentexceptionapi.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}