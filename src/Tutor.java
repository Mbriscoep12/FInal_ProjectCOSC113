import java.util.ArrayList;
import java.util.Scanner;

//Tutors should be able to list their subjects, availability, decline and accept appointments
public class Tutor extends Account  {
    private String Role= "Tutor";
    private String subject;
    ArrayList<Appointment> Appointments = new ArrayList<>();

    //Tutor with subject
    Tutor(String username, String password, String Name, String Lastname, String subject) {
        super(username, password, Name, Lastname);
        setRole(Role);
        setSubject(subject);
    }

    //Tutor without subject
    Tutor(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
        setRole(Role);
    }

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getRole() {
        return Role;
    }
    public void setRole(String role) {
        Role = role;
    }
}
