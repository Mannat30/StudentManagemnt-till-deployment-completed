package studentdemo.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import studentdemo.student.model.Course;

public interface course extends JpaRepository<Course,Integer> {
}
