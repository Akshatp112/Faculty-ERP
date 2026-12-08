package erp;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User,Long> { java.util.Optional<User> findByEmailIgnoreCase(String email); }
