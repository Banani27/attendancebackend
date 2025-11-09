package in.sp.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.sp.main.dto.LeaveRequestDto;
import in.sp.main.entity.LeaveRequest;
import in.sp.main.enums.LeaveStatus;
import in.sp.main.repo.LeaveRequestRepository;

@Service
public class TeacherService {
	private final LeaveRequestRepository leaveRequestRepository;

    public TeacherService(LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public LeaveRequest applyLeave(LeaveRequestDto dto) {
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setTeacherId(dto.getTeacherId());
        leaveRequest.setStartDate(dto.getStartDate());
        leaveRequest.setEndDate(dto.getEndDate());
        leaveRequest.setReason(dto.getReason());
        leaveRequest.setStatus(LeaveStatus.PENDING); 
        return leaveRequestRepository.save(leaveRequest);
    }

    public List<LeaveRequest> getTeacherLeaves(Long teacherId) {
        
        return leaveRequestRepository.findByTeacherIdOrderByStartDateDesc(teacherId);
    }
}



