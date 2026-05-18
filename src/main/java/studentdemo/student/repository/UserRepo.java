package studentdemo.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import studentdemo.student.model.Userr;

import java.util.Optional;

public interface UserRepo
        extends JpaRepository<Userr,Integer>{

    Optional<Userr>
    findByUsername(
            String username
    );
}