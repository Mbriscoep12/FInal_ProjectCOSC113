import java.util.*;
import java.util.Arrays;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args){
        Set_Appointments();

    }
    public static void Set_Appointments(){
        Scanner sc = new Scanner(System.in);
        ArrayList<Appointment> appointments = new ArrayList<Appointment>();
        appointments.add(new Appointment("Monday","Math", 11.));

        Appointment a1 = appointments.getFirst();

        a1.Appointment_Info();

//        int count = 0; // number of appointments stored so far
//
//        while (count < appointments.length) {
//            // Input receivers
//            System.out.println("Enter Subject ");
//            String subject = sc.next();
//
//            System.out.println("Enter Day of the week ");
//            String dayOfTheWeek = sc.next();
//
//            System.out.println("Enter Time: ");
//            double time = sc.nextDouble();
//
//            Appointment temp = new Appointment(dayOfTheWeek, subject, time);
//
//            // Check for time conflicts against existing appointments
//            boolean conflict = false;
//            for (int j = 0; j < count; j++) {
//                if (appointments[j].getTime() == temp.getTime()
//                        && appointments[j].getDate().equals(temp.getDate())) {
//                    conflict = true;
//                    break;
//                }
//            }
//            if (conflict) {
//                System.out.println("Schedule was not set due to a time conflict on this day.");
//            } else {
//                appointments[count] = temp; // assign to the next free index
//                count++;
//                System.out.println("Appointment added.");
//            }
//        }
}}