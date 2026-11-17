import java.util.*;
//Admin should have full Account control
public class Admin extends Account{
    private String Role;
    //Admin Account Creation
    Admin(String username, String password, String Name, String Lastname, String Role) {
        super(username, password, Name, Lastname);
        setRole(Role);
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }
}
