package StudentRecordSystem;

import java.util.*;

public class StudentManager
{
    private List<Student> students;

    public StudentManager()
    {
        students = new ArrayList<>();
    }

    public void loadStudents()
    {
        students = FileUtil.readStudentsFromFile();
        System.out.println("Loaded students from file:");
        viewAllStudents();
        FileUtil.showFileAttributes();
        FileUtil.readRandomRecord();
    }

    public void saveStudents()
    {
        FileUtil.writeStudentsToFile(students);
    }

    public void addStudent()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(roll, name, email, course, marks));
        System.out.println("Student added successfully!\n");
    }

    public void viewAllStudents()
    {
        Iterator<Student> it = students.iterator();
        while (it.hasNext())
        {
            System.out.println(it.next());
        }
    }

    public void searchByName(String name)
    {
        for (Student s : students)
        {
            if (s.getName().equalsIgnoreCase(name))
            {
                System.out.println("Student Found:\n" + s);
                return;
            }
        }
        System.out.println("No student found with name: " + name);
    }

    public void deleteByName(String name)
    {
        Iterator<Student> it = students.iterator();
        boolean removed = false;

        while (it.hasNext())
        {
            if (it.next().getName().equalsIgnoreCase(name))
            {
                it.remove();
                removed = true;
            }
        }

        if (removed)
            System.out.println("Student deleted successfully!");
        else
            System.out.println("No student found with that name.");
    }

    public void sortByMarks()
    {
        students.sort(new ComparatorByMarks());
        System.out.println("Sorted Student List by Marks:");
        viewAllStudents();
    }
}
