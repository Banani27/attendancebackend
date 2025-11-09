package in.sp.main.dto;

public class StudentStatus {
    private Long studentId;
    
    private boolean present; 
    
    public Long getStudentId() {
        return studentId;
    }
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    
   
    public boolean isPresent() { 
        return present;
    }
    
    public void setPresent(boolean present) { 
        this.present = present;
    }
    
}