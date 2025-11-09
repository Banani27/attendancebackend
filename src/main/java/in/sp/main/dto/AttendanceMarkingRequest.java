package in.sp.main.dto;

import java.time.LocalDate;
import java.util.List;

public class AttendanceMarkingRequest {
    private Long subjectId;
    private LocalDate date;
    private List<StudentStatus> studentStatuses;
	public Long getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(Long subjectId) {
		this.subjectId = subjectId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public List<StudentStatus> getStudentStatuses() {
		return studentStatuses;
	}
	public void setStudentStatuses(List<StudentStatus> studentStatuses) {
		this.studentStatuses = studentStatuses;
	}
	@Override
	public String toString() {
		return "AttendanceMarkingRequest [subjectId=" + subjectId + ", date=" + date + ", studentStatuses="
				+ studentStatuses + "]";
	}
    
}
