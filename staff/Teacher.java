package univrcity.staff;
import java.util.Scanner;
import univrcity.model.*;

public class Teacher extends Person{
    private String subject;

public Teacher(String name, int age, String subject) {
            super(name, age);
            this.subject = subject;
        }

        public static Teacher createTeacher() {
            Scanner scanner = new Scanner(System.in);
            String teacherName = "";
            boolean validTeacherName = false;

            while (!validTeacherName) {
                System.out.print("Enter teacher name: ");
                teacherName =scanner.nextLine();
                if (teacherName.matches("[a-zA-Zأ-ي ]+")) {
                    validTeacherName = true;
                } else {
                    System.out.println("Rong:  Please enter name contain of character just ");
                }
            }

            int teacherAge = 0;
            boolean validTeacherAge = false;

            while (!validTeacherAge) {
                System.out.print("Enter teacher age: ");
                if (scanner.hasNextInt()) {
                    teacherAge =scanner.nextInt();
                    if (teacherAge >= 0) {
                        validTeacherAge = true;
                    } else {
                        System.out.println(" The age must be a positive number. ");
                    }
                } else {
                    System.out.println("Rong: Please enter a correct number: ");
                   scanner.next();
                }
            }
           scanner.nextLine();

            System.out.print(" Enter the subject that the teacher teaches: ");
            String subject =scanner.nextLine();
scanner.close();
            return new Teacher(teacherName, teacherAge, subject);
        }

        @Override
        public String toString(){
            return "Teacher "+super.toString()+" subject "+subject;
        }
      

}