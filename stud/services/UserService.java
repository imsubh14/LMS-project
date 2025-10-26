package services;
import java.util.ArrayList;
import java.util.List;
import models.Student;

public class UserService {
    private List<Student> students = new ArrayList<>();

    public void registerStudent(String name, String username, String password) {
        for (Student s : students) {
            if (s.getUsername().equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }
        Student newStudent = new Student(name, username, password);
        students.add(newStudent);
        System.out.println("Registration successful! Your Student ID: " + newStudent.getId());
    }

    public Student loginStudent(String username, String password) {
        for (Student s : students) {
            if (s.getUsername().equals(username) && s.getPassword().equals(password)) {
                return s;
            }
        }
        System.out.println("Invalid username or password.");
        return null;
    }

    public List<Student> getAllStudents() {
        return students;
    }
}
