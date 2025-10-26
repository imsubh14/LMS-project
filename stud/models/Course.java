package models;

public class Course {
    private String id1 = "gupta";
    private String password1 = "shubh123";

    private String id2 = "krishna";
    private String password2 = "krishna123";

    public boolean login(String enteredId, String enteredPassword) {
        return (id1.equals(enteredId) && password1.equals(enteredPassword))
            || (id2.equals(enteredId) && password2.equals(enteredPassword));
    }
}
