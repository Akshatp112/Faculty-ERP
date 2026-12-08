package erp;
import jakarta.persistence.*;
@Entity @Table(name="employees") public class Employee { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long employeeId; public String firstName,lastName,email,title,photographPath; @ManyToOne @JoinColumn(name="department") public Department department; }
