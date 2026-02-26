package univrcity;

import java.util.LinkedList;
import java.util.Scanner;

import univrcity.model.StudentAcount;
import univrcity.model.Subjects;
import univrcity.ui.*;

public class Main{
    public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
        LinkedList<StudentAcount> students = new LinkedList<>();
                LinkedList<Subjects> catalog = new LinkedList<>();
        StudentOperations operations = new StudentOperations(scanner, students);
        StudentCLI studentCLI=new StudentCLI( scanner,  operations);
        CourseAdder adder=new CourseAdder(catalog, scanner);

        while (true) {
            System.out.print("""
                \n=== Main Menu ===
                1. Student operations
                2. View student subjects
                3. Teacher operations
                4. add courses
                Enter your choice: """);

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    studentCLI.run();         
                    break;
                case "2":
                 if (operations.getStudentCount() == 0) {
        System.out.println("add a student befor add a subject : ");
    } else {
                    SubjectViewer.displaySubjectsForStudent(students);}
                    break;
                    
                case "3":
                Teachersediting staffUI = new Teachersediting(scanner); 
                    staffUI.start();
                    break;
                case "4":
                   adder.addNewCourse();
                   break;
                    case"5":
                    System.out.println("good bay!! ");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
