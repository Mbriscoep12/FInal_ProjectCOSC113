import java.util.ArrayList;

//Should be able to register qualified tutors
public class Academic_Support_Coordinator extends Account implements Create_Appointment{
    private String Role;

    Academic_Support_Coordinator(String username, String password, String Name, String Lastname, String Role) {
        super(username, password, Name, Lastname);
        setRole(Role);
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
