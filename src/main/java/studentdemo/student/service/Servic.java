package studentdemo.student.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import studentdemo.student.Exception.studentnotfoundexception;
import studentdemo.student.dto.StudentDTO;
import studentdemo.student.model.Modell;
import studentdemo.student.repository.repo;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.Pageable;

import java.util.List;

import static java.util.Arrays.stream;

@Service
public class Servic {

    private final repo rep;

    public Servic(repo rep){

        this.rep = rep;
    }
    public Page<Modell>
    getStudents(
            int page,
            int size){

        Pageable pageable =

                PageRequest.of(
                        page,
                        size
                );

        return rep.findAll(pageable);
    }
    // GET ALL STUDENTS
    public List<StudentDTO> find(){

        List<Modell> student =
                rep.findAll();

        return student.stream()

                .map(s ->

                        new StudentDTO(

                                s.getId(),

                                s.getName()
                        )
                )

                .toList();
    }

    // GET STUDENT BY ID
    public StudentDTO find(int id){

        Modell student = rep.findById(id)

                .orElseThrow(() ->

                        new studentnotfoundexception(
                                "Student not found")
                );

        return new StudentDTO(

                student.getId(),

                student.getName()
        );
    }

    // SAVE STUDENT
    public Modell get(Modell stu){

        return rep.save(stu);
    }

    // DELETE STUDENT
    public String dd(int id){

        rep.deleteById(id);

        return "deleted";
    }

    // SEARCH BY NAME
    public List<StudentDTO>
    searchbyname(String name){

        List<Modell> st =
                rep.findByName(name);

        return st.stream()

                .map(s ->

                        new StudentDTO(

                                s.getId(),

                                s.getName()
                        )
                )

                .toList();
    }
    public List<StudentDTO> customeSearch(String name){
        List<Modell>student=rep.customSearch(name);
        return student.stream().map(s->new StudentDTO(s.getId(),s.getName())).toList();

    }
    public List<StudentDTO> custom(String email){
        List<Modell>std=rep.custom(email);
        if(std.isEmpty()){
            throw new studentnotfoundexception("No matching email");
        }
        return std.stream().map(s->new StudentDTO(s.getId(),s.getName())).toList();

    }

    public Page<Modell>gett(int page ,int size,String sortby){
        Pageable pag=PageRequest.of(page,size, Sort.by(sortby));
        return rep.findAll(pag);
    }
}