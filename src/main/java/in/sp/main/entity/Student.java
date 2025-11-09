package in.sp.main.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentId; 
    private String name;
    private String email;
    
    @ManyToMany
    @JsonIgnore
    @JoinTable(
    	    name = "student_subjects",
    	    // ✅ CORRECT: Wrap the single annotation in an array (curly braces)
    	    joinColumns = { @JoinColumn(name = "student_id") }, 
    	    
    	    // ✅ CORRECT: Wrap the single annotation in an array (curly braces)
    	    inverseJoinColumns = { @JoinColumn(name = "subject_id") }
    	)
    private Set<Subject> subjects = new HashSet<>();
    
    
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public Set<Subject> getSubjects() {
		return subjects;
	}
	public void setSubjects(Set<Subject> subjects) {
		this.subjects = subjects;
	}
	
	private Student(Long id, String studentId, String name, String email, Set<Subject> subjects) {
		super();
		this.id = id;
		this.studentId = studentId;
		this.name = name;
		this.email = email;
		this.subjects = subjects;
	}
	private Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", studentId=" + studentId + ", name=" + name + ", email=" + email + ", subjects="
				+ subjects + "]";
	}

	
}
