import services.StudentServiceDB;
import java.util.Scanner;

/**
 * Main Program
 * Author: Kalaiyarasi T
 */
public class MainDB {
    public static void main(String[] args) {
        StudentServiceDB service = new StudentServiceDB();
        Scanner sc = service.getScanner();
        int choice;

        do {
            System.out.println("\n===== Student Management System (MongoDB) =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks");
            System.out.println("3. View Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Enter number 1-5");
                continue;
            }

            switch(choice) {
                case 1 -> service.addStudent();
                case 2 -> service.addMarks();
                case 3 -> service.viewStudents();
                case 4 -> service.deleteStudent();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("❌ Invalid choice!");
            }
        } while(choice != 5);

        sc.close();
    }
}