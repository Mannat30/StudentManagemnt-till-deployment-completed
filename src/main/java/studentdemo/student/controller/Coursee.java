package studentdemo.student.controller;

import org.springframework.web.bind.annotation.*;
import studentdemo.student.model.Course;
import studentdemo.student.service.Couu;

import java.util.List;

@RestController
public class Coursee {
    private final Couu cr;

    public Coursee(Couu cr){
        this.cr=cr;
    }
    @GetMapping("/course")
    public List<Course> find(){
        return cr.find();
    }
    @PostMapping("/course")
    public Course display(@RequestBody Course cc){
        return cr.addc(cc);
    }


}
