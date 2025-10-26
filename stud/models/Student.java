package models;
import java.util.ArrayList;
import java.util.List;

public class Student {
    private static int idCounter = 1000;
    private int id;
    private String name;
    private String username;
    private String password;
    private List<String> enrolledCourses = new ArrayList<>();

    public Student(String name, String username, String password) {
        this.id = ++idCounter;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public List<String> getEnrolledCourses() { return enrolledCourses; }

    public void enroll(String courseName) {
        if (!enrolledCourses.contains(courseName)) {
            enrolledCourses.add(courseName);
            System.out.println("Enrolled in: " + courseName);
        } else {
            System.out.println("Already enrolled in this course!");
        }
    }

    public void showDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        // System.out.println("Username: " + username);
        System.out.println("Enrolled Courses: " + (enrolledCourses.isEmpty() ? "None" : enrolledCourses));
    }
}
