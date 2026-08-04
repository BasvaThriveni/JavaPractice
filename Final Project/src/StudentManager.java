import java.util.ArrayList;
public class StudentManager{
    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {
        studentList.add(student);
        System.out.println(" Student added successfully!");
    }
    public void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println(" No students found.");
            return;
        }

        for (Student s : studentList) {
            System.out.println(s);
        }
    }
    public void updateStudent(int id, String newName, String newCourse) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                s.setName(newName);
                s.setCourse(newCourse);
                System.out.println(" Student updated successfully!");
                return;
            }
        }
        System.out.println(" Student with ID " + id + " not found.");
    }
    public void deleteStudent(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                studentList.remove(s);
                System.out.println(" Student deleted successfully!");
                return;
            }
        }
        System.out.println(" Student with ID " + id + " not found.");
    }
}
