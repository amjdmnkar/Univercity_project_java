package univrcity.staff;
import univrcity.model.*;
import java.util.Scanner;
public class Prof extends Person {
    private String phdSource;

    public Prof(String name, int age, String phdSource) {
        super(name, age);
        this.phdSource = phdSource;
    }

    public static Prof createProfessor() {
        Scanner scanner = new Scanner(System.in);
        String professorName = "";
        boolean validProfessorName = false;

        while (!validProfessorName) {
            System.out.print("Enter professor age : ");
            professorName =scanner.nextLine();
            if (professorName.matches("[a-zA-Z/*أ-ي */]+")) {
                validProfessorName = true;
            } else {
                System.out.println(" Rong: Please enter name contain of character just ");
            }
        }

        int professorAge = -1;
        boolean validProfAge = false;

        while (!validProfAge) {
            System.out.print(" Enter professor age : ");
            if (scanner.hasNextInt()) {
                professorAge =readIInt(scanner,"age between 32-> 65 ",32,65);
                if (professorAge >= 0) {
                    validProfAge = true;
                } else {
                    System.out.println(" The age must be a positive number .");
                }
            } else {
                System.out.println(" Rong: Please enter a correct number:");
               scanner.next(); // تجاوز الإدخال غير الصحيح
            }
        }
       scanner.nextLine();

        System.out.print(" Enter a place of graduated :  ");
        String phdSource =scanner.nextLine();

        return new Prof(professorName, professorAge, phdSource);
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
    public String getPhdSource() { 
        return phdSource;
     }


    @Override
    public String toString(){
        return "professor"+ super.toString()+"place of graduated : "+phdSource;
    }
    }
   
