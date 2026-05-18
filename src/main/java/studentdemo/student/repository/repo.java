package studentdemo.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import studentdemo.student.model.Modell;

import java.util.List;

public interface
repo extends JpaRepository<Modell,Integer> {
    List<Modell> findByName(String name);
    List<Modell>findByEmail(String email);
    @Query(
            "SELECT s FROM Modell s where s.name=:name"

    )
//    @Query(
//           " SELECT s From Modell s where s.email=:email""
//    )
    List<Modell>customSearch(
            @Param("name")
            String name
    );
    @Query(
            " SELECT s From Modell s where s.email=:email"
    )
    List<Modell>custom(
            @Param("email")
            String email
    );


}
