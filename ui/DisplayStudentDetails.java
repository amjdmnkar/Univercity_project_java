package univrcity.ui;
import java.time.LocalDate;

import univrcity.model.*;

public class DisplayStudentDetails {
    private StudentAcount student;
    
    // المُنشئ يأخذ كائن طالب لإظهاره
    public DisplayStudentDetails(StudentAcount student) {
        this.student = student;
    }
    
    //يثود بيعرض كل بيانات الطالب  
    public void displayDetails() {
        System.out.println("----- the student information -----");
        System.out.println("name: " + student.getName());
        System.out.println("age: " + student.getAge());
        System.out.println("level: " + student.getLevel());
        System.out.println("Financial Summary : " + student.getBalance() + "SYR POUND");
        
        System.out.println("source of cert  " + student.getCertSource());

LocalDate date = student.getCertDate();     // يمكن يرجع null
System.out.println("date of  cert  " +
        (date != null ? date : " un confirmeted"));//الاول اذا تحقق والتاني 'ايلس'

         System.out.println("Registered Courses:");
for (StudentSubject ss : student.getRegisteredSubjects()) {
    System.out.println(  ss.getSubject().getName() + " | status: " + (ss.isPassed() ? "Passed" : "Failed"));
}
        
        }
       
           

        
     
    }

