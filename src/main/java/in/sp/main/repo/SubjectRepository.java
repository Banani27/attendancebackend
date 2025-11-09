package in.sp.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
      public List<Subject> findByTeacherId(Long teacherId);
}
