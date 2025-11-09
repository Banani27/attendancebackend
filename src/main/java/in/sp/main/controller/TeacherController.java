package in.sp.main.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.dto.AttendanceMarkingRequest;
import in.sp.main.dto.LeaveRequestDto;
import in.sp.main.entity.AttendanceRecord;
import in.sp.main.entity.LeaveRequest;
import in.sp.main.entity.Student;
import in.sp.main.entity.Subject;
import in.sp.main.service.AttendanceService;
import in.sp.main.service.TeacherService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200") 
public class TeacherController {
	
	 private final TeacherService teacherService;
	    private final AttendanceService attendanceService;

	    public TeacherController(TeacherService teacherService, AttendanceService attendanceService) {
	        this.teacherService = teacherService;
	        this.attendanceService = attendanceService;
	    }	    
	    
	    @PostMapping("/leave/apply")
	    public ResponseEntity<LeaveRequest> applyLeave(@RequestBody LeaveRequestDto dto) {
	        LeaveRequest newLeave = teacherService.applyLeave(dto);
	        return ResponseEntity.ok(newLeave);
	    }

	   
	    @GetMapping("/leave/teacher/{teacherId}")
	    public ResponseEntity<List<LeaveRequest>> getTeacherLeaves(@PathVariable Long teacherId) {
	        List<LeaveRequest> leaves = teacherService.getTeacherLeaves(teacherId);
	        return ResponseEntity.ok(leaves);
	    }

	    
	    @GetMapping("/subjects/teacher/{teacherId}")
	    public ResponseEntity<List<Subject>> getSubjectsByTeacher(@PathVariable Long teacherId) {
	        List<Subject> subjects = attendanceService.getSubjectsByTeacher(teacherId);
	        return ResponseEntity.ok(subjects);
	    }

	  
	    @GetMapping("/students/subject/{subjectId}")
	    public ResponseEntity<List<Student>> getStudentsForAttendance(@PathVariable Long subjectId) {
	        List<Student> students = attendanceService.getStudentsForSubject(subjectId);
	        return ResponseEntity.ok(students);
	    }

	    
	    @PostMapping("/attendance/mark")
	    public ResponseEntity<List<AttendanceRecord>> markAttendance(@RequestBody AttendanceMarkingRequest request) {
	        List<AttendanceRecord> records = attendanceService.markAttendance(request);
	        return ResponseEntity.ok(records);
	    }
	}

