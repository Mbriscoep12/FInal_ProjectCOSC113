import java.util.ArrayList;
import java.util.Scanner;

//Should be able to register qualified tutors
public class Academic_Support_Coordinator extends Account implements Menus{
    private String Role = "Support Coordinator";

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


    public void AppointmentCreation(ArrayList<Appointment> SetAppointments) {
        Scanner sc = new Scanner(System.in);
        //inputs
        System.out.println("Enter day");
        String dayofweek = sc.nextLine();

        System.out.println("Enter Time");
        String Time = sc.nextLine();

        System.out.println("Enter Tutor");
        String Tutor = sc.nextLine();

    }

    public void Tutor_Request(String subject, double gpa, String name, String LastName, ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);
        //Checks if they qualify
        if(gpa < 3.0){
            System.out.println("Request Denied.");
        }
        else
            System.out.println("Enter Username: ");
        String UserName = sc.nextLine();

            System.out.println("Enter Password: ");
            String Password = sc.nextLine();
            Account NewAccountTutor = new Tutor(name,LastName,UserName,Password,Role,subject);
            System.out.println("Account created.");
            AccountList.add(NewAccountTutor);
    }

    @Override
    public void MainMenu() {

    }
}
