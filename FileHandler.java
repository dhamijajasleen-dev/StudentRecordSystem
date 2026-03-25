import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_PATH = "C:/Users/dhami/OneDrive/Desktop/StudentRecordSystem/data/students.txt";

    public static void saveStudents(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            System.out.println("Students saved to: " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println("Reading line: " + line);
                String[] data = line.split(",");

                if (data.length == 6) {
                    Student s = new Student(
                            data[0].trim(),
                            data[1].trim(),
                            data[2].trim(),
                            data[3].trim(),
                            data[4].trim(),
                            Double.parseDouble(data[5].trim())
                    );
                    students.add(s);
                }
            }

            System.out.println("Loaded students: " + students.size());

        } catch (IOException e) {
            System.out.println("No existing file found or error reading file: " + e.getMessage());
        }

        return students;
    }
}
