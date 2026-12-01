import java.util.ArrayList;
import java.util.Scanner;

//Should be able to register qualified tutors
public class Academic_Support_Coordinator extends Account {
    private String Role = "Support Coordinator";

    Academic_Support_Coordinator(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    //Creates appointments for tutor and student
    public void AppointmentCreation(ArrayList<Account> AccountList, ArrayList<Appointment> Appointments) {
        Scanner sc = new Scanner(System.in);
        //inputs
        System.out.println("Enter day: ");
        String dayofweek = sc.nextLine();

        System.out.println("Enter Time: ");
        Double Time = sc.nextDouble();

        System.out.println("Enter Tutor: ");
        String Tutor = sc.nextLine();

        System.out.println("Enter Student: ");
        String student = sc.nextLine();


        System.out.println("Enter Subject: ");
        String subject = sc.nextLine();


        //Selects tutor and student
        Tutor SelectedTutor = null;
        Student SelectedStudent = null;

        for(Account account : AccountList){
            if(account instanceof Tutor && account.getName().equals(Tutor)){
                SelectedTutor = (Tutor) account;
                break;
            }
        }
        for(Account students: AccountList){
            if (students instanceof Student && students.getName().equals(student)){
               SelectedStudent = (Student) students;
               break;
            }
        }

        Appointment newAppointment = new Appointment(dayofweek,subject, Time, SelectedTutor,SelectedStudent);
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
            try {
                SelectedTutor.Appointments.add(newAppointment);
            } catch (NullPointerException e) {
                System.out.println("Null pointer exception detected. ");
            }
            System.out.println(Appointments.size() == 1
                    ? "First appointment made."
                    : "Appointment has been set.");
        }
    }


    public void MainMenu(ArrayList<Account> AccountList, ArrayList<Appointment> Appointments) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Choice: ");

        int choice = sc.nextInt();

        switch (choice){
            case 1:
                this.AppointmentCreation(AccountList,Appointments);
            case 2:
                Account.Tutor_Request(AccountList);
        }

    }



}


