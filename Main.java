package StudentRecordSystem;
import java.util.*;
public class Main
{
    public static void main(String[] args)
    {
        StudentManager manager = new StudentManager();
        manager.loadStudents();

        Scanner sc = new Scanner(System.in);
        int choice;

        do
        {
            System.out.println("===== Capstone Student Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete by Name");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Save and Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    manager.addStudent();
                    break;

                case 2:
                    manager.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    manager.searchByName(searchName);
                    break;

                case 4:
                    System.out.print("Enter name to delete: ");
                    String delName = sc.nextLine();
                    manager.deleteByName(delName);
                    break;

                case 5:
                    manager.sortByMarks();
                    break;

                case 6:
                    manager.saveStudents();
                    System.out.println("Records saved. Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);
    }
}

