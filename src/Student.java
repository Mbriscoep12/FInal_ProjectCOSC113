import java.util.ArrayList;
import java.util.Scanner;

//Students should only be able to set appointments and leave comments on appointments
public class Student extends Account{
    private String Role = "Student";
    ArrayList<Appointment> Appointments = new ArrayList<>();


    Student(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
    }
    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }
}


