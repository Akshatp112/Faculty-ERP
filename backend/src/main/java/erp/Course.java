package erp;
import jakarta.persistence.*;
@Entity @Table(name="courses") public class Course { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long courseId; public String courseCode,name,description; public Integer year,term,credits,capacity; }
