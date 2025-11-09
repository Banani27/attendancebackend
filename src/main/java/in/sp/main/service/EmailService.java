package in.sp.main.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    public void sendAbsenceNotification(String recipientEmail, String studentName, String subjectName, LocalDate date) {
        System.out.println("--- EMAIL SENT SIMULATION ---");
        System.out.printf("TO: %s%n", recipientEmail);
        System.out.printf("SUBJECT: Absence Notification for %s%n", date);
        System.out.printf("BODY: Dear %s, you were marked absent for the subject '%s' on %s. Please submit a leave request if required.%n",
                studentName, subjectName, date);
        System.out.println("-----------------------------");
    }
}
