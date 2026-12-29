package studentmanagement;

public interface StudentOperations {
    void addStudent(Student student);
    void viewStudents();
    void searchStudent(int id);
    void deleteStudent(int id);
}
