package in.sp.main.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long subjectId;
    private Long studentId;
    private LocalDate date;
    private boolean isPresent;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(Long subjectId) {
		this.subjectId = subjectId;
	}
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public boolean isPresent() {
		return isPresent;
	}
	public void setPresent(boolean isPresent) {
		this.isPresent = isPresent;
	}
	private AttendanceRecord(Long id, Long subjectId, Long studentId, LocalDate date, boolean isPresent) {
		super();
		this.id = id;
		this.subjectId = subjectId;
		this.studentId = studentId;
		this.date = date;
		this.isPresent = isPresent;
	}
	
	
	public AttendanceRecord() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "AttendanceRecord [id=" + id + ", subjectId=" + subjectId + ", studentId=" + studentId + ", date=" + date
				+ ", isPresent=" + isPresent + "]";
	}
    
}
