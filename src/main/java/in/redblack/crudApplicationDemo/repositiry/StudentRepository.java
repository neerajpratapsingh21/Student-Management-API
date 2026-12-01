package in.redblack.crudApplicationDemo.repositiry;
import in.redblack.crudApplicationDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface StudentRepository extends JpaRepository<Student,Long> {
    Optional<Student> findByIdAndDeletedIsFalse(Long id);

    List<Student> findByDeletedIsFalse();

    Optional<Student> findByIdAndDeletedIsTrue(Long id);

    List<Student> findByNameAndDeletedIsFalse(String name);

    Optional<Student> findByRollNoAndDeletedIsFalse(int rollNo);

    boolean existsByEmail(String email);


    // Optional<Students> findByIdAndDeletedIsFalse(Long id);
    //List<Students> findByDeleteIsFalse();
}

