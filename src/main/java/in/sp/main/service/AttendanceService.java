package in.sp.main.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import in.sp.main.dto.AttendanceMarkingRequest;
import in.sp.main.dto.StudentStatus;
import in.sp.main.entity.AttendanceRecord;
import in.sp.main.entity.Student;
import in.sp.main.entity.Subject;
import in.sp.main.repo.AttendanceRecordRepository;
import in.sp.main.repo.StudentRepository;
import in.sp.main.repo.SubjectRepository;

@Service
public class AttendanceService { 
	private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final AttendanceRecordRepository attendanceRecordRepository;
    private final EmailService emailService;

public AttendanceService(StudentRepository studentRepository, SubjectRepository subjectRepository,
                         AttendanceRecordRepository attendanceRecordRepository, EmailService emailService) {
    this.studentRepository = studentRepository;
    this.subjectRepository = subjectRepository;
    this.attendanceRecordRepository = attendanceRecordRepository;
    this.emailService = emailService;
}

public List<Subject> getSubjectsByTeacher(Long teacherId) {
    return this.subjectRepository.findByTeacherId(teacherId);
}

public List<Student> getStudentsForSubject(Long subjectId) {
  
    Subject subject = subjectRepository.findById(subjectId)
        .orElseThrow(() -> new IllegalArgumentException("Subject not found with ID: " + subjectId));
    
   
    return List.copyOf(subject.getStudents()); 
}

public List<AttendanceRecord> markAttendance(AttendanceMarkingRequest request) {
   
    Subject subject = subjectRepository.findById(request.getSubjectId())
            .orElseThrow(() -> new IllegalArgumentException("Subject not found."));

    
    List<StudentStatus> statuses = request.getStudentStatuses();
    if (statuses == null) {
        
        throw new IllegalArgumentException("Attendance data is missing. 'studentStatuses' list cannot be null.");
    }
    
    List<AttendanceRecord> savedRecords = statuses.stream().map(status -> {
        Student student = studentRepository.findById(status.getStudentId())
                .orElseThrow(() -> new IllegalArgumentException("Student not found."));

       
        Optional<AttendanceRecord> existingRecord = attendanceRecordRepository
                .findBySubjectIdAndStudentIdAndDate(request.getSubjectId(), student.getId(), request.getDate());

       
        AttendanceRecord record = existingRecord.orElseGet(AttendanceRecord::new);
       

        record.setSubjectId(request.getSubjectId());
        record.setStudentId(student.getId());
        record.setDate(request.getDate());
        record.setPresent(status.isPresent());

        
        if (!status.isPresent()) {
            emailService.sendAbsenceNotification(student.getEmail(), student.getName(), subject.getName(), request.getDate());
        }

        return attendanceRecordRepository.save(record);
    }).collect(Collectors.toList());

    return savedRecords;
}
}
