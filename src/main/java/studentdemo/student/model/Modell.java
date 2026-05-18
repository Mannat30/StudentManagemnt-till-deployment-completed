package studentdemo.student.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.*;



@Entity
@Table(name="student")
public class Modell {
    @Id
    public int id;
    @ManyToOne
    @JoinColumn(name="course_id")
    private Course cour;
    @NotBlank(message="Name should not blank")
    public String name;
    @Size(
            min=2,
            max=20,
            message="Course length should be between 2 and 20"
    )

    public String course;
    @Email(message="email not null")
    public String email;
    public Modell(){}

   public Modell(int id, String name, String course,String email){
       this.id=id;
       this.name=name;
       this.course=course;
       this.email=email;
   }
     public Course getCour(){
        return cour;
}
public void setCour(Course cour){
        this.cour=cour;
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

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
