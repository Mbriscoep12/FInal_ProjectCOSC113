import java.util.*;
//Admin should have full Account control
public class Admin extends Account {
    private String Role = "Admin";
    //Admin Account Creation
    Admin(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }


}