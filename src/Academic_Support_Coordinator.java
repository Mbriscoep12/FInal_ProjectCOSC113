import java.util.ArrayList;
import java.util.Scanner;

//Should be able to register qualified tutors
public class Academic_Support_Coordinator extends Account {
    private String Role = "Support Coordinator";

    Academic_Support_Coordinator(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

}