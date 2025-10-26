package services;
import java.util.Scanner;
import java.util.List;
import models.Student;

public class CourseService {
    public void addStudentToCourse(Scanner sc, List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.print("Enter student username if u want course: ");
        String uname = sc.nextLine();

        Student found = null;
        for (Student s : students) {
            if (s.getUsername().equals(uname)) {
                found = s;
                break;
            }
        }

        if (found == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter course name: ");
        String cname = sc.nextLine();
        found.enroll(cname);
    }
}
