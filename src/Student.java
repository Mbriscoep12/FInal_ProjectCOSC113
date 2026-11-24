import java.util.ArrayList;
import java.util.Scanner;

//Students should only be able to set appointments and leave comments on appointments
public class Student extends Account implements Menus{
    private String Role = "Student";
    ArrayList<Appointment> Appointments;


    Student(String username, String password, String Name, String Lastname, String Role) {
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
    //Might be deleted
    public void AppointmentCreation(ArrayList<Appointment> SetAppointments) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Enter Subject (or 'quit' to exit): ");
            String subject = sc.next();
            if (subject.equalsIgnoreCase("quit")) {
                break;
            }
            System.out.println("Enter Day of the week: ");
            String dayOfTheWeek = sc.next();

            System.out.println("Enter Time: ");
            double time = sc.nextDouble();

            Appointment newAppointment = new Appointment(dayOfTheWeek, subject, time);

            // Check for conflicts against every existing appointment
            boolean conflict = false;
            for (Appointment existing : SetAppointments) {
                if (existing.conflictsWith(newAppointment)) {
                    conflict = true;
                    break;
                }
            }
            if (conflict) {
                System.out.println("Appointment wasn't made (time slot already taken).");
            } else {
                SetAppointments.add(newAppointment);
                System.out.println(SetAppointments.size() == 1
                        ? "First appointment made."
                        : "Appointment has been set.");
            }

        }

    }


    //Makes Appointments for tutor and student
    public void CreateAppointment(Student student, Double time, String subject, String Day, Tutor tutor) {
        Appointment newAppointment = new Appointment(Day,subject, time, tutor, this);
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

