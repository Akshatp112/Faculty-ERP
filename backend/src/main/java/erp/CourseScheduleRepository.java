package erp;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseScheduleRepository extends JpaRepository<CourseSchedule,Long> {
 java.util.List<CourseSchedule> findByAssignment_Faculty_EmployeeId(Long id);
}