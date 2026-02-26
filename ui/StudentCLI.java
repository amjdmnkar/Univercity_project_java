package univrcity.ui;

import java.util.Scanner;

public class StudentCLI {
    private final Scanner scanner;
    private final StudentOperations operations ;
 public StudentCLI(Scanner scanner, StudentOperations operations) {
        this.scanner    = scanner;
        this.operations = operations;
    }
    public  void run() {
        while (true) {
           switch (menu()) {
    case 1:
        operations.registerNewStudent();
        break;
    case 2:
        operations.registerSubject();
        break;
    case 3:
       operations.withdraw();
        break;
    case 4:
        operations.viewRegistration();
        break;
    case 5:
        operations.setSubjectStatus();
        break;
    case 6:
        operations.showEnrollmentStats();
        break;
   
    case 7:
        System.out.println("Bye!");
        return;
    default:
        System.out.println("Invalid choice.");
        break;
}

        }
    }

    private int menu() {
        while (true) {
            
        
        System.out.print("""
            \n1.add new student 
            2. add subject
            3. remove subject
            4. View registration
            5. Set subject status (pass/fail)
            6. Show enrollment stats
            7. Exit
            Enter choice: """);
       try {
        int choice = Integer.parseInt(scanner.nextLine().trim());
        if (choice > 0 && choice < 9) {
          return choice;
        } else {
            System.out.println("choose betwwn 1->8 numbers");
        }
    } catch (NumberFormatException e) {
        System.out.println("enter the right number");
    }
       
    }
}
    }

  