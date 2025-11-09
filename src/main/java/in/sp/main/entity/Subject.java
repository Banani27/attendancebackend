package in.sp.main.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String code;
    private Long teacherId; // Foreign key to Teacher
 // *** ADDED MAPPING ***
    // This defines the Many-to-Many relationship.
    // 'mappedBy' indicates that the 'Student' entity owns the relationship (it has the join column).
    @ManyToMany(mappedBy = "subjects")
    private Set<Student> students = new HashSet<>(); 
    // *********************
    
    
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public Long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}
	
	// You'll need a getter for students:
    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }	
    
	
	private Subject(Long id, String name, String code, Long teacherId, Set<Student> students) {
		super();
		this.id = id;
		this.name = name;
		this.code = code;
		this.teacherId = teacherId;
		this.students = students;
	}
	private Subject() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Subject [id=" + id + ", name=" + name + ", code=" + code + ", teacherId=" + teacherId + ", students="
				+ students + "]";
	}
	
}