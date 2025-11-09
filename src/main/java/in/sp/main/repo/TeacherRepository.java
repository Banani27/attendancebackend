package in.sp.main.repo;
import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
	
}
