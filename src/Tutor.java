import java.util.ArrayList;

//Tutors should be able to list their subjects, availability, decline and accept appointments
public class Tutor extends Account implements Create_Appointment{
    private String Role;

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
    public void AppointmentCreation(ArrayList<Appointment> SetAppointments) {

    }

    @Override
    public void AppointmentInfo() {

    }
}
