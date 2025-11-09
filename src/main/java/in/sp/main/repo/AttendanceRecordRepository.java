package in.sp.main.repo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.AttendanceRecord;

public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {
  
    Optional<AttendanceRecord> findBySubjectIdAndStudentIdAndDate(Long subjectId, Long studentId, LocalDate date);
    List<AttendanceRecord> findBySubjectIdAndDate(Long subjectId, LocalDate date);
}
