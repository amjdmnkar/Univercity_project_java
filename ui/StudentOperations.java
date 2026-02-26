package univrcity.ui;
import univrcity.io.StudentsFile;

import univrcity.model.*;
import java.util.LinkedList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class StudentOperations {
    
    LinkedList <Integer>idlist;
     static final int firstcash=4500000;
    
     public StudentOperations(Scanner scanner) {
        this.scanner = scanner;
    }
    //------------------------------------------
     public StudentOperations(Scanner scanner, LinkedList<StudentAcount> students) {
        this.scanner = scanner;
        this.students = students;
    }
    //----------------------------------
    public StudentOperations(Scanner scanner,
                             LinkedList<StudentAcount> students,
                             LinkedList<Subjects> catalog) {
        this.scanner = scanner;
        this.students = students;
        this.catalog = catalog;
    }
    
    //-----------------------------------
    Scanner scanner;
 private LinkedList <StudentAcount> students;
     private  LinkedList<Subjects> catalog;
 
private static final DateTimeFormatter DATE_FMT=DateTimeFormatter.ofPattern("uuuu-MM-dd");
//--------------------------------------------------
  
//---------------------------------------------------------------------------
//---------------------------------------------------------------------------
public void registerNewStudent() {
        String name=null;
        int id;
        int age=0,level=0;

        double balance=firstcash;
         boolean i=true;
         //-------------------------------------------------
       
    id = AutoId.getId();  

         //------------------------------------------
         System.out.println("inter the name of student : /like: 'ahmad ali' ");
        while(i){
             name = scanner.nextLine().trim();
         if(name.matches("^[\\p{L}\\s]+$")){
             
             i=false;
           }
           else{
            System.out.println("eror\n enter the right name !!!// note!  you must including jast alphabet letters ");
             
           }
        }

     age = readInt("Enter student age (18 ->80): ", 18, 80);
        //-------------------------------------------------------------------
             level = readInt("Enter student level (1->10): ", 1, 10);
      //------------------------------------------------------------------------------
     
     
        //---------o------------------o------------------o-------------------o---------------------//
       String src;
while (true) {
    System.out.print("Enter certificate source: ");
    src = scanner.nextLine().trim();
    if (src.matches("^[\\p{L}\\s]+$")) break;
    System.out.println("Error! Only letters and spaces allowed.");
}
 LocalDate certDate;
while (true) {
    System.out.print("Enter certificate date (YYYY-MM-DD): ");
    String input = scanner.nextLine().trim();
    try {
        certDate = LocalDate.parse(input, DATE_FMT);   // DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE
        break;
    } catch (DateTimeParseException e) {
        System.out.println("Invalid format. Example: 2024-12-31");
    }
   }
        StudentAcount st = new StudentAcount(name, id, age, level, balance);
        st.setCertificate(certDate);
        students.add(st);

        System.out.println("Student"+name+" added with ID: " + id);
   }
   //------------------------------------------------------------------
   public void registerSubject() {
    if (students.isEmpty()) {
        System.out.println("there is no stuedents yet , add a student first : ");
        return;
    }

        StudentAcount st = pickStudent();
        if (st == null) return;

        System.out.print("Enter subject name: ");
        String subjectName =scanner.nextLine().trim();
        Subjects subject = new Subjects(subjectName, 6); 
        if (st.addSubject(subject, false)) {
            System.out.println("Subject added.");
        } else {
            System.out.println("Failed to add subject.");
        }
    }
    //-----------------------------------------------------------------
    public int getStudentCount() { return students.size(); }

//---------------------------------------------------
 public void dropSubject() {
        StudentAcount st = pickStudent();
        if (st == null) return;

        System.out.print("Enter subject name to drop: ");
        String name =scanner.nextLine().trim();
        if (st.removeSubject(name)) {
            System.out.println("Subject dropped.");
        } else {
            System.out.println("Subject not found.");
        }
    }
    //----------------------------------------------------------------
    public void viewRegistration() {
        StudentAcount st = pickStudent();
        if (st != null) {
            st.printRegistrationSummary();
        }
    }
    //-----------------------------------------------------------
public void setSubjectStatus() {
        StudentAcount st = pickStudent();
        if (st == null) return;

        System.out.print("Enter subject name: ");
        String name =scanner.nextLine().trim();
        StudentSubject ss = st.findSubject(name);

        if (ss == null) {
            System.out.println("Subject not found.");
            return;
        }

        System.out.print("Mark as (p)ass / (f)ail ? ");
        String ans =scanner.nextLine().trim().toLowerCase();
        ss.setPassed(ans.startsWith("p"));
        System.out.println("Status updated.");
    }
    //----------------------------------------------------------------
     public void withdraw() {
        StudentAcount st = pickStudent();
        if (st == null) return;

        System.out.print("Enter subject name to withdraw: ");
        String name =scanner.nextLine().trim();
        if (st.withdrawSubject(name)) {
            System.out.println("Withdraw successful. Partial fee refunded.");
        } else {
            System.out.println("Not registered in that subject.");
        }
    }
//-----------------------------------------------------------------------------
public void showEnrollmentStats() {
        System.out.println("\n=== Enrollment stats ===");
        System.out.println("Total students: " + students.size());
        for (StudentAcount s : students) {
            System.out.printf("• %-12s (ID: %d)%n", s.getName(), s.getId());
        }
    }
    //------------------------------------------------------------------------------------
    public StudentAcount pickStudent() {
        if (students.isEmpty()) {
        System.out.println("no students added yet . ");
        return null;
    }
        int id = readInt("Enter student ID: ", 1, Integer.MAX_VALUE);
        for (StudentAcount s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        System.out.println("Student not found.");
        return null;
    }
    //----------------------------------------------------------+----------
     public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(scanner.nextLine().trim());
                if (v >= min && v <= max) return v;
            } catch (Exception ignored) { }
            System.out.println("Invalid input.");
        }
    }
}
