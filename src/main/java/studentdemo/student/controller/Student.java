package studentdemo.student.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import studentdemo.student.dto.StudentDTO;
import studentdemo.student.model.Modell;
import studentdemo.student.service.Servic;
import jakarta.validation.Valid;
import java.util.List;

@RestController
public class Student {

    private final Servic sss;

    public Student(Servic sss){

        this.sss = sss;
    }

    // GET ALL
    @GetMapping("students/")
    public ResponseEntity<List<StudentDTO>>
    gett(){

        List<StudentDTO> stud =
                sss.find();

        return ResponseEntity.ok(stud);
    }

    // SAVE
    @PostMapping("students/")
    public ResponseEntity<Modell>
    give( @Valid @RequestBody Modell mm){

        Modell stu = sss.get(mm);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(stu);
    }

    // GET BY ID
    @GetMapping("students/{id}")
    public ResponseEntity<StudentDTO>
    find(@PathVariable int id){

        StudentDTO stu =
                sss.find(id);

        return ResponseEntity.ok(stu);
    }

    // SEARCH BY NAME
    @GetMapping("students/name/{name}")

    public ResponseEntity<List<StudentDTO>>
    searchbyname(
            @PathVariable String name){

        return ResponseEntity.ok(
                sss.searchbyname(name));
    }
    @GetMapping("/students/page")

    public Page<Modell> page(

            @RequestParam int page,

            @RequestParam int size){

        return sss.getStudents(
                page,
                size);
    }
    @GetMapping("studentget/{name}")
    public ResponseEntity<List<StudentDTO>>see(@PathVariable String name){
        return ResponseEntity.ok(sss.customeSearch(name));
    }
    @GetMapping("/student/email")
    public ResponseEntity<List<StudentDTO>>vee(@RequestParam String email){
        return ResponseEntity.ok(sss.custom(email));
    }
    @GetMapping("/stu")
    public Page<Modell>get(@RequestParam int page,@RequestParam int size,@RequestParam String sort){
        return sss.gett(page,size,sort);
    }
}