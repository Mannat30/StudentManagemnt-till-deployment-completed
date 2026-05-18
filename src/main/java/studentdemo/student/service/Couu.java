package studentdemo.student.service;

import org.springframework.stereotype.Service;
import studentdemo.student.model.Course;
import studentdemo.student.repository.course;

import java.util.List;

@Service
public class Couu {
private final course cour;
    public Couu(course cour){
        this.cour = cour;
    }
//
    public Course addc(Course c){
        return cour.save(c);
    }
    public List<Course> find(){
        return cour.findAll();
    }
}
