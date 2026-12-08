package erp;
import jakarta.persistence.*;
@Entity @Table(name="faculty_courses") public class FacultyCourse { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne @JoinColumn(name="faculty") public Employee faculty; @ManyToOne @JoinColumn(name="course_id") public Course course; }
