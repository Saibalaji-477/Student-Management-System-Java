package p1;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        // Load data from file at startup
        service.loadFromFile();

        int choice;
        do {
        	System.out.println("1. Add Student");
        	System.out.println("2. View All Students");
        	System.out.println("3. Search Student by ID");
        	System.out.println("4. Delete Student by ID");
        	System.out.println("5. Update Student by ID");
        	System.out.println("6. Save & Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    service.addStudent(new Student(id, name, age, course));
                    break;

                case 2:
                    service.viewAll();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    service.searchById(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    service.deleteById(sc.nextInt());
                    break;
                case 5:
                    System.out.print("Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine(); // consume newline
                    service.updateById(updateId, sc);
                    break;

                case 6:
                    // Save before exiting
                    service.saveToFile();
                    System.out.println("👋 Exiting... Bye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
