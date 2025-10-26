import java.util.Scanner;
import models.*;
import services.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        CourseService courseService = new CourseService();
        Course Course = new Course();

        while (true) {
            System.out.println("\n----- Kendriya Vidyalaya -----");
            System.out.println("1. Student Registration");
            System.out.println("2. Instructor Login");
            System.out.println("3. Student Login");
            System.out.println("4. Exit...phir zarur aana ");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter username: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter password: ");
                    String pass = sc.nextLine();
                    userService.registerStudent(name, uname, pass);
                    break;

                case "2":
                    System.out.print("Enter instructor ID: ");
                    String iid = sc.nextLine();
                    System.out.print("Enter instructor password: ");
                    String ipass = sc.nextLine();
                    if (Course.login(iid, ipass)) {
                        System.out.println("Instructor login successful!");
                        courseService.addStudentToCourse(sc, userService.getAllStudents());
                    } else {
                        System.out.println("Invalid instructor credentials.");
                    }
                    break;

                case "3":
                    System.out.print("Enter username: ");
                    String suname = sc.nextLine();
                    System.out.print("Enter password: ");
                    String spass = sc.nextLine();
                    Student loggedIn = userService.loginStudent(suname, spass);
                    if (loggedIn != null) {
                        loggedIn.showDetails();
                    }
                    break;

                case "4":
                    System.out.println("Nikal yaha se.....");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again budddy.");
            }
        }
    }
}
