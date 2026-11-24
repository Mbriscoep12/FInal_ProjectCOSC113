import java.util.ArrayList;
import java.util.Scanner;

//Tutors should be able to list their subjects, availability, decline and accept appointments
public class Tutor extends Account{
    private String Role= "Tutor";
    private String subject;
    ArrayList<Appointment> appointments;

    //Tutor with subject
    Tutor(String username, String password, String Name, String Lastname, String Role, String subject) {
        super(username, password, Name, Lastname);

    }

    //Tutor without subject
    Tutor(String username, String password, String Name, String Lastname, String Role) {
        super(username, password, Name, Lastname);

    }
    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    @Override


    @Override
    public void AppointmentInfo() {

    }
}
