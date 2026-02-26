package univrcity.ui;

import java.util.LinkedList;
import java.util.Scanner;
import univrcity.model.*;


public class SubjectViewer {

    /**
     * هي الميثود منشان تعرض كل الواد يلي مسجلهم الطالبو 
     * "id" و بتبحث من خلال الاسم او ال 
     *  
     */
    public static void displaySubjectsForStudent(LinkedList<StudentAcount> studentList) {
        
    Scanner scanner = new Scanner(System.in);
     System.out.println("choose  what want to search : \n");
    System.out.println("1. search by ID");
    System.out.println("2. search by name  \n");
    System.out.print(" chose 1 or 2 ");
    int choice = scanner.nextInt();
    scanner.nextLine(); 

    StudentAcount selectedStudent = null;

    if (choice == 1) {
           
        //  "id"البحث من خلال ال 

           
        
    System.out.print("enter the ID  ");
     int searchId = scanner.nextInt();
    scanner.nextLine();
            
for (StudentAcount student : studentList) {
        
if (student.getId() == searchId) {
 selectedStudent = student;
    break;
     
}
  }
  } 
  else if (choice == 2)
   {
 //البحث من خلال الاسم 

 System.out.print(" enter student name  ");
String searchName = scanner.nextLine().trim();

 for (StudentAcount student : studentList) {

 if (student.getName() != null && student.getName().equalsIgnoreCase(searchName)) {
 selectedStudent = student;
    break;
    }
    }
    }
        
 else {

 System.out.println("  eror!! enter just 1 or 2   ");
 scanner.close();
 return;
    
}

if (selectedStudent == null) {
 System.out.println("student not founded ");
 scanner.close();
 return;
        }

/*
عرض بيانات الطالب
 و عرض مواد الطالب
 */ 

selectedStudent.printRegistrationSummary();
selectedStudent.printSubjectStatus();
        

        }
    }

