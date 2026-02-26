/*  univrcity/ui/TeachersEditing.java  */
package univrcity.ui;

import univrcity.staff.Engineer;
import univrcity.staff.Prof;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Teachersediting {

    
    private final Scanner scanner;
    private final List<Engineer> engineers;
    private final List<Prof>     professors;

   //----------------------------------------------
    public Teachersediting(Scanner scanner) {
        this.scanner    = scanner;
        this.engineers  = new ArrayList<Engineer>();
        this.professors = new ArrayList<Prof>();
    }

   
    public Teachersediting() {
        this(new Scanner(System.in));
    }

  //------------------------------------------
    public void start() {
        while (true) {
            System.out.println();
            System.out.println("--- Teacher Operations ---");
            System.out.println("1. Add engineer");
            System.out.println("2. Add professor");
            System.out.println("3. Show all engineers");
            System.out.println("4. Show all professors");
            System.out.println("5. Back to main menu");
            System.out.print("Enter choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    engineers.add(Engineer.createEngineer( scanner));
                    break;

                case 2:
                    professors.add(Prof.createProfessor());
                    break;

                case 3:
                    showEngineers();
                    break;

                case 4:
                    showProfessors();
                    break;

                case 5:
                    return;      

                default:
                    System.out.println("wrong choice! try again.  ");
                    break;
            }
        }
    }

   //-------------------------------------------------------------------------
    private int readInt() {//مشان الادخال الخاطئ
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    /** طباعة جميع المهندسين. */
    private void showEngineers() {
        if (engineers.isEmpty()) {
            System.out.println("No engineers yet.");
            return;
        }
        System.out.println("\n--- Engineers ---");
        for (Engineer e : engineers) {
            System.out.println(e);
        }
    }

    /** طباعة جميع الأساتذة. */
    private void showProfessors() {
        if (professors.isEmpty()) {
            System.out.println("No professors yet.");
            return;
        }
        System.out.println("\n--- Professors ---");
        for (Prof p : professors) {
            System.out.println(p);
        }
    }
}
