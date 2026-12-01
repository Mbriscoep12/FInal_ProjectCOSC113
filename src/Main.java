import java.util.*;
import java.util.Arrays;
import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        //Saves Appointments
        ArrayList<Appointment> appointments = new ArrayList<>();

        //Account list
        ArrayList<Account> AccountList = new ArrayList<>();
        ArrayList<Tutor> TutorList = new ArrayList<>();
        ArrayList<Student> StudentList = new ArrayList<>();

        //Default Users
        Account NewAccount1 = new Admin("admin","1234","John","Admin");
        Account NewAccount2 = new Academic_Support_Coordinator("Support","2222","Joe", "Supports");
        Account NewAccount3 = new Tutor("Tutor","3333","Titi", "Detutor");
        Account NewAccount4 = new Student("Student","4444","Jane","Doe");
        AccountList.add(NewAccount1);
        AccountList.add(NewAccount2);
        AccountList.add(NewAccount3);
        AccountList.add(NewAccount4);

        //Account Creation Test
        Admin.Create_Account(AccountList);
        Login(AccountList);

//        Set_Appointments(appointments);

//        Create_Account(AccountList);
//        AccountList[0].Display_Account();
    }
    //Used by Admin, Tutor, Student, and Support Coordinator
//    public static void Set_Appointments(ArrayList<Appointment> SetAppointments){
//        Scanner sc = new Scanner(System.in);
//        //Inputs for appointments
//        while(true){
//            System.out.println("Enter Subject (or 'quit' to exit): ");
//            String subject = sc.next();
//            if (subject.equalsIgnoreCase("quit")) {
//                break;
//            }
//            System.out.println("Enter Day of the week: ");
//            String dayOfTheWeek = sc.next();
//
//            System.out.println("Enter Time: ");
//            double time = sc.nextDouble();
//
//
//
////            Appointment newAppointment = new Appointment(dayOfTheWeek, subject, time);
//
//            // Check for conflicts against every existing appointment
//            boolean conflict = false;
//            for (Appointment existing : SetAppointments) {
//                if (existing.conflictsWith(newAppointment)) {
//                    conflict = true;
//                    break;
//                }
//            }
//            if (conflict) {
//                System.out.println("Appointment wasn't made (time slot already taken).");
//            } else {
//                SetAppointments.add(newAppointment);
//                System.out.println(SetAppointments.size() == 1
//                        ? "First appointment made."
//                        : "Appointment has been set.");
//            }
//
//        }
//        //Checks if ArrayList is accessible
//        for (Appointment appointment : SetAppointments) {
//            appointment.Appointment_Info();
//        }
//
//    }

    //Login System
    public static void Login(ArrayList<Account> AccountList){
        //Inputs
        Scanner sc = new Scanner(System.in);
        Account LoggedIn = null;

        System.out.println("Enter Username: ");
        String Username = sc.nextLine();

        System.out.println("Enter Password");
        String Password = sc.nextLine();

        //Checks if password or username is correct
        for (Account account: AccountList){
            if(account.getUsername().equals(Username)){
                if(account.getPassword().equals(Password)){
                    LoggedIn = account;
                }
            }
        }
        if (LoggedIn != null){
            System.out.println("User successfully signed in: "+ LoggedIn.getUsername());


        }
        else{
            System.out.println("Invalid combo.");
        }

    }


}