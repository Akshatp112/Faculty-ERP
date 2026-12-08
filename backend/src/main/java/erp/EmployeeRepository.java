package erp;
import org.springframework.data.jpa.repository.*;
import jakarta.persistence.LockModeType;
import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
 Optional<Employee> findByEmailIgnoreCase(String email);
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select e from Employee e where lower(e.email)=lower(:email)") Optional<Employee> lockByEmail(@org.springframework.data.repository.query.Param("email") String email);
}