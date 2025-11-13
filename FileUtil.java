package StudentRecordSystem;

import java.io.*;
import java.util.*;

public class FileUtil
{
    private static final String FILE_NAME = "students.txt";

    public static List<Student> readStudentsFromFile()
    {
        List<Student> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME)))
        {
            String line;
            while ((line = br.readLine()) != null)
            {
                String[] parts = line.split(",");
                if (parts.length == 5)
                {
                    int rollNo = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String email = parts[2];
                    String course = parts[3];
                    double marks = Double.parseDouble(parts[4]);
                    list.add(new Student(rollNo, name, email, course, marks));
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("File not found or error reading file. A new file will be created on save.");
        }

        return list;
    }

    public static void writeStudentsToFile(List<Student> students)
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME)))
        {
            for (Student s : students)
                bw.write(s.toCSV() + "\n");

            System.out.println("Data saved successfully to " + FILE_NAME);
        }
        catch (IOException e)
        {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void showFileAttributes()
    {
        File file = new File(FILE_NAME);
        System.out.println("\n--- File Attributes ---");
        System.out.println("File Name: " + file.getName());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Size: " + file.length() + " bytes");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("------------------------\n");
    }

    public static void readRandomRecord()
    {
        try (RandomAccessFile raf = new RandomAccessFile("students.txt", "r"))
        {
            long length = raf.length();
            long position = length / 2;
            raf.seek(position);
            String line = raf.readLine();
            System.out.println("Random Record Read:\n" + line);
        }
        catch (IOException e)
        {
            System.out.println("Error reading random record: " + e.getMessage());
        }
    }
}
