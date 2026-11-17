import java.util.*;
import java.util.Arrays;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        //Saves Appointments
        ArrayList<Appointment> appointments = new ArrayList<>();
        //Account list
        ArrayList<Account> AccountList = new ArrayList<>();
        //Default Users
        Account NewAccount1 = new Admin("admin","1234","John","Admin","Admin");
        Account NewAccount2 = new Academic_Support_Coordinator("Support","2222","Joe", "Supports", "Support Coordinator");
        Account NewAccount3 = new Tutor("Tutor","3333","Titi", "Detutor","Tutor");
        Account NewAccount4 = new Student("Student","4444","Jane","Doe", "Student");

        AccountList.add(NewAccount1);
        AccountList.add(NewAccount2);
        AccountList.add(NewAccount3);
        AccountList.add(NewAccount4);
        Login(AccountList);

//        Set_Appointments(appointments);

//        Create_Account(AccountList);
//        AccountList[0].Display_Account();
    }
    public static void Set_Appointments(ArrayList<Appointment> SetAppointments){
        Scanner sc = new Scanner(System.in);
        //Inputs for appointments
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
        //Checks if ArrayList is accessible
        for (Appointment appointment : SetAppointments) {
            appointment.Appointment_Info();
        }

    }

    public static void Create_Account(ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);

        //Setting New Account values
        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter Last Name: ");
        String LastName = sc.nextLine();

        System.out.println("Enter Username: ");
        String UserName = sc.nextLine();

        System.out.println("Enter Password: ");
        String Password = sc.nextLine();

        System.out.println("Enter Role: ");
        String Role = sc.nextLine();

        //New Account Creation (Make sure this is only accessible to Admin)
        switch (Role){
            case "Admin":
                Account NewAccountAD = new Admin(name,LastName,UserName,Password,Role);
                System.out.println("New Admin Account created");
            case "Support Coordinator":
                Account NewAccountASC = new Academic_Support_Coordinator(name,LastName,UserName,Password,Role);
                System.out.println("New Academic_Support_Coordinator Account created");
            case "Tutor":
                Account NewAccountTutor = new Tutor(name,LastName,UserName,Password,Role);
                System.out.println("New Tutor Account created");
            case "Student":
                Account NewAccountStudent = new Student(name,LastName,UserName,Password,Role);
                System.out.println("New Student Account created");
            default:
                System.out.println("Invalid role.");
        }


        //Checks if there is any account space
//        for(int i = 0; i<AccountList.length;){
//            if (AccountList[i] == null) {
//                AccountList[i] = NewAccount;
//                System.out.println("Account successfully Created.");
//                break;
//            }
//        }
        try {
            for (Account account : AccountList) {
                account.Display_Account();
            }
        } catch (Exception e) {
           System.out.println("List ends here");
           Create_Account(AccountList);
        }


    }
    //Login System
    public static void Login(ArrayList<Account> AccountList){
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