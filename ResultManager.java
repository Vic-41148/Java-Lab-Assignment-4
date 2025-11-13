import java.util.InputMismatchException;
import java.util.Scanner;

public class ResultManager {

    private Student[] students;
    private int studentCount;
    private Scanner scanner;

    public ResultManager(int capacity) {
        students = new Student[capacity];
        studentCount = 0;
        scanner = new Scanner(System.in);
    }

    public void addStudent() throws InvalidMarksException {
        try {
            System.out.print("Enter Roll Number: ");
            int roll = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            Integer[] marks = new Integer[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                marks[i] = scanner.nextInt();
            }

            Student s = new Student(roll, name, marks);
            s.validateMarks();

            if (studentCount < students.length) {
                students[studentCount++] = s;
                System.out.println("Student added successfully. Returning to main menu...");
            } else {
                System.out.println("Error: Student storage is full.");
            }

        } catch (InputMismatchException ime) {
            System.out.println("Input error: Please enter integer values for roll and marks. Returning to main menu...");
            scanner.nextLine();
        }
    }

    public void showStudentDetails() {
        try {
            System.out.print("Enter Roll Number to search: ");
            int searchRoll = scanner.nextInt();

            Student found = null;
            for (int i = 0; i < studentCount; i++) {
                if (students[i] != null && students[i].getRollNumber() == searchRoll) {
                    found = students[i];
                    break;
                }
            }

            if (found != null) {
                found.displayResult();
                System.out.println("Search completed.");
            } else {
                System.out.println("Student with roll number " + searchRoll + " not found.");
            }

        } catch (InputMismatchException ime) {
            System.out.println("Input error: Please enter a valid integer roll number. Returning to main menu...");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    public void mainMenu() {
        boolean running = true;
        try {
            while (running) {
                System.out.println("\n===== Student Result Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. Show Student Details");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice;
                try {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                } catch (InputMismatchException ime) {
                    System.out.println("Invalid choice input. Please enter integers 1-3. Returning to main menu...");
                    scanner.nextLine();
                    continue;
                }

                switch (choice) {
                    case 1:
                        try {
                            addStudent();
                        } catch (InvalidMarksException ime) {
                            System.out.println("Error: " + ime.getMessage() + " Returning to main menu...");
                        }
                        break;
                    case 2:
                        showStudentDetails();
                        break;
                    case 3:
                        System.out.println("Exiting program. Thank you!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1, 2 or 3.");
                }
            }
        } finally {
            if (scanner != null) {
                scanner.close();
            }
            System.out.println("Scanner closed. Program terminated.");
        }
    }

    public static void main(String[] args) {
        ResultManager manager = new ResultManager(100);
        manager.mainMenu();
    }

    static class Student {
        private int rollNumber;
        private String studentName;
        private Integer[] marks;

        public Student(int rollNumber, String studentName, Integer[] marks) {
            this.rollNumber = rollNumber;
            this.studentName = studentName;
            this.marks = marks;
        }

        public int getRollNumber() {
            return rollNumber;
        }

        public void validateMarks() throws InvalidMarksException {
            if (marks == null || marks.length != 3) {
                throw new InvalidMarksException("Missing marks data; all three subject marks must be provided.");
            }
            for (int i = 0; i < marks.length; i++) {
                Integer m = marks[i];
                if (m == null) {
                    throw new InvalidMarksException("Null marks for subject " + (i + 1) + ".");
                }
                if (m < 0 || m > 100) {
                    throw new InvalidMarksException("Invalid marks for subject " + (i + 1) + ": " + m);
                }
            }
        }

        public double calculateAverage() {
            int sum = 0;
            for (int i = 0; i < marks.length; i++) {
                sum += marks[i];
            }
            return (double) sum / marks.length;
        }

        public void displayResult() {
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Student Name: " + studentName);
            System.out.print("Marks: ");
            for (int i = 0; i < marks.length; i++) {
                System.out.print(marks[i] + (i < marks.length - 1 ? " " : ""));
            }
            System.out.println();
            double avg = calculateAverage();
            System.out.println("Average: " + avg);
            String result = (avg >= 35.0 && allSubjectsPassed()) ? "Pass" : "Fail";
            System.out.println("Result: " + result);
        }

        private boolean allSubjectsPassed() {
            for (int m : marks) {
                if (m < 35) return false;
            }
            return true;
        }
    }

    static class InvalidMarksException extends Exception {
        public InvalidMarksException(String message) {
            super(message);
        }
    }
}