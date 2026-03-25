import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        students = FileHandler.loadStudents();
    }

    public void addStudent(Student student) {
        students.add(student);
        FileHandler.saveStudents(students);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getStudentId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(String id) {
        Student s = findStudentById(id);
        if (s != null) {
            students.remove(s);
            FileHandler.saveStudents(students);
            return true;
        }
        return false;
    }

    public boolean updateStudent(String id, String fullName, String course, String unitsEnrolled, String status,
            double wam) {
        Student s = findStudentById(id);
        if (s != null) {
            s.setFullName(fullName);
            s.setCourse(course);
            s.setUnitsEnrolled(unitsEnrolled);
            s.setStatus(status);
            s.setWam(wam);
            FileHandler.saveStudents(students);
            return true;
        }
        return false;
    }
}