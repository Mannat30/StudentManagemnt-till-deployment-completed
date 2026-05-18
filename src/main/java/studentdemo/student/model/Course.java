package studentdemo.student.model;

import jakarta.persistence.*;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name="course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
//    @OneToMany(mappedBy = "cour")
//
//@JsonIgnore
//
//private List<Modell> student;
@OneToMany(
        mappedBy = "cour",
cascade=CascadeType.ALL)

@JsonIgnore
private List<Modell> student;

    public Course(){}
    public Course(int id,String name,List<Modell>student){
        this.id=id;
        this.name=name;
        this.student=student;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Modell> getStudent() {
        return student;
    }

    public void setStudent(List<Modell> student) {
        this.student = student;
    }
}
