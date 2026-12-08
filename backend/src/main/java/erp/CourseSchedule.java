package erp;
import jakarta.persistence.*;
@Entity @Table(name="faculty_course_schedule") public class CourseSchedule {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne @JoinColumn(name="assignment_id") public FacultyCourse assignment;
 public String day; public java.time.LocalTime startTime,endTime;
}