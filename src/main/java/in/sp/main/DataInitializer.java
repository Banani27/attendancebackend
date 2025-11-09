//package in.sp.main;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import in.sp.main.entity.Student;
//import in.sp.main.entity.Subject;
//import in.sp.main.entity.Teacher;
//import in.sp.main.repo.StudentRepository;
//import in.sp.main.repo.SubjectRepository;
//import in.sp.main.repo.TeacherRepository;
//
//@Component
//public class DataInitializer implements CommandLineRunner {
//
//	@Override
//	public void run(String... args) throws Exception {
//		// TODO Auto-generated method stub
//		
//	}

//    private final TeacherRepository teacherRepository;
//    private final StudentRepository studentRepository;
//    private final SubjectRepository subjectRepository;
//
//    public DataInitializer(TeacherRepository teacherRepository, StudentRepository studentRepository, SubjectRepository subjectRepository) {
//        this.teacherRepository = teacherRepository;
//        this.studentRepository = studentRepository;
//        this.subjectRepository = subjectRepository;
//    }
//
//    public void run(String... args) {
//        // Create Teacher
//        Teacher teacher = new Teacher(null, "Teacher Centurion", "teacher.centurion@school.edu");
//        teacher = teacherRepository.save(teacher);
//        Long teacherId = teacher.getId();
//
//        // Create Students
//        studentRepository.save(new Student(null, "STU101", "Alice Smith", "alice@student.edu"));
//        studentRepository.save(new Student(null, "STU102", "Bob Johnson", "bob@student.edu"));
//        studentRepository.save(new Student(null, "STU103", "Charlie Brown", "charlie@student.edu"));
//        studentRepository.save(new Student(null, "STU104", "Diana Prince", "diana@student.edu"));
//
//        // Create Subjects and assign to Teacher
//        subjectRepository.save(new Subject(null, "Data Structures", "CS-301", teacherId));
//        subjectRepository.save(new Subject(null, "Operating Systems", "CS-302", teacherId));
//        subjectRepository.save(new Subject(null, "Web Development", "IT-405", teacherId));
//        subjectRepository.save(new Subject(null, "Discrete Math", "MA-201", teacherId));
//
//        System.out.println("\n--- Initial Data Loaded ---");
//        System.out.println("Teacher ID (Use this in API calls): " + teacherId);
//        System.out.println("---------------------------\n");
//    }
//}
