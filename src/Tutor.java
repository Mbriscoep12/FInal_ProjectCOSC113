import java.util.ArrayList;
import java.util.Scanner;

//Tutors should be able to list their subjects, availability, decline and accept appointments
public class Tutor extends Account implements Menus{
    private String Role= "Tutor";
    private String subject;
    ArrayList<Appointment> Appointments;

    //Tutor with subject
    Tutor(String username, String password, String Name, String Lastname, String Role, String subject) {
        super(username, password, Name, Lastname);
        setRole(Role);
        setSubject(subject);
    }

    //Tutor without subject
    Tutor(String username, String password, String Name, String Lastname, String Role) {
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

    //Makes Appointments for tutor and student
    public void CreateAppointment(Student student, Double time, String subject, String Day, Tutor tutor) {

        Appointment newAppointment = new Appointment(Day,subject, time, this, student);
        boolean conflict = false;
        for (Appointment existing : Appointments) {
            if (existing.conflictsWith(newAppointment)) {
                conflict = true;
                break;
            }
        }
        if (conflict) {
            System.out.println("Appointment wasn't made (time slot already taken).");
        } else {
            //Adds to tutor and Student
            Appointments.add(newAppointment);

            System.out.println(Appointments.size() == 1
                    ? "First appointment made."
                    : "Appointment has been set.");
        }

    }

    @Override
    public void MainMenu() {

    }
}
