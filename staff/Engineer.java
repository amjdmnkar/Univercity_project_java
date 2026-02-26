  package univrcity.staff;
import java.util.Scanner;
import univrcity.model.Person;
 public class Engineer extends Person {
    public Engineer(String name, int age) {
        super(name, age);
    }

    public static Engineer createEngineer(Scanner scanner) {
        String engineerName = "";
        boolean validEngineerName = false;

        while (!validEngineerName) {
            System.out.print(" Enter engineer name : ");
            engineerName =scanner.nextLine();
            if (engineerName.matches("^[\\p{IsAlphabetic}\\s]{2,40}$"
)) {
                validEngineerName = true;
            } else {
                System.out.println(" Rong: Please enter name contain of character just. ");
            }
        }

        int engineerAge = -1;
        boolean validAge = false;

        while (!validAge) {
            System.out.print(" Enter engineer age :  ");
            if (scanner.hasNextInt()) {
                engineerAge =readIInt(scanner,"age between 22-> 65 ",22,65);
                if (engineerAge >= 23) {
                    validAge = true;
                } else {
                    System.out.println("The age must be a  number >23.");
                }
            } else {
                System.out.println(" Rong: Please enter a correct number:");
               scanner.nextLine(); // تجاوز الإدخال غير الصحيح
            }
        }
       scanner.nextLine(); // لتجاوز سطر الإدخال بعد قراءة الرقم
       
        return new Engineer(engineerName, engineerAge);
        
    }
    private static int readIInt(Scanner scanner,String msh,int min,int max) {//مشان الادخال الخاطئ
        while (true) {
          
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }
    
  
@Override
public String toString(){
    return "engineer "+super.toString();
}

}