package erp;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FacultyCourseRepository extends JpaRepository<FacultyCourse,Long> { java.util.List<FacultyCourse> findByFaculty_EmployeeId(Long id); void deleteByFaculty_EmployeeId(Long id); }
