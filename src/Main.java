import java.util.*;
import java.util.Arrays;

public class Main {

    public static void main(String[] args){
        Set_Appointments();

    }
    public static void Set_Appointments(){
        Scanner sc = new Scanner(System.in);
        Appointment[] appointments = new Appointment[5];

        //Input Receivers
        System.out.println("Enter Subject ");
        String subject = sc.next();

        System.out.println("Enter Day of the week ");
        String DayOfTheWeek = sc.next();

        System.out.println("Enter Time: ");
        Double TIME = sc.nextDouble();

        Appointment Temp= new Appointment(DayOfTheWeek,subject,TIME);

        //Assign new appointments to arrays
        for(int i = 0; true; i++){
             if (appointments[i] == null) {
                appointments[i] = Temp;
                System.out.println("Appointment made successfully.");
            }
            //Checks for Time conflicts
            if (appointments[i].getTime() == Temp.getTime() && appointments[i].getDate() == Temp.getDate()) {
                System.out.println("Schedule was not set due to the time confliction on this day.");
                break;
            }
            else
                System.out.println("Appointment can't be made due to scheduling.");
            break;
        }
    }
}