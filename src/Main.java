import java.util.*;
import java.util.Arrays;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args){
        Set_Appointments();

    }
    public static void Set_Appointments(){
        Scanner sc = new Scanner(System.in);
        ArrayList<Appointment> appointments = new ArrayList<>();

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
            for (Appointment existing : appointments) {
                if (existing.conflictsWith(newAppointment)) {
                    conflict = true;
                    break;
                }
            }

            if (conflict) {
                System.out.println("Appointment wasn't made (time slot already taken).");
            } else {
                appointments.add(newAppointment);
                System.out.println(appointments.size() == 1
                        ? "First appointment made."
                        : "Appointment has been set.");
            }
        }
    }
}