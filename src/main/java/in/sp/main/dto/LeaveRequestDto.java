package in.sp.main.dto;

import java.time.LocalDate;

public class LeaveRequestDto {
    private Long teacherId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
	public Long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	
	private LeaveRequestDto(Long teacherId, LocalDate startDate, LocalDate endDate, String reason) {
		super();
		this.teacherId = teacherId;
		this.startDate = startDate;
		this.endDate = endDate;
		this.reason = reason;
	}
	@Override
	public String toString() {
		return "LeaveRequestDto [teacherId=" + teacherId + ", startDate=" + startDate + ", endDate=" + endDate
				+ ", reason=" + reason + "]";
	}
    
}
