import java.util.ArrayList;
import java.util.Scanner;

//Students should only be able to set appointments and leave comments on appointments
public class Student extends Account{
    private String Role = "Student";
    ArrayList<Appointment> Appointments;


    Student(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
    }
    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }



//    //Might be deleted
//    public void AppointmentCreation(ArrayList<Appointment> SetAppointments) {
//        Scanner sc = new Scanner(System.in);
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
//            Appointment newAppointment = new Appointment(dayOfTheWeek, subject, time);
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
//
//    }

    //Makes Appointments for tutor and student
    public void CreateAppointment(Student student,ArrayList<Account> AccountList) {
        Scanner sc = new Scanner(System.in);

        String Day, subject;
        System.out.println("Enter Day: ");
        Day = sc.nextLine();

        System.out.println("Enter Subject: ");
        subject = sc.nextLine();

        System.out.println("Enter Time: ");
        Double time = sc.nextDouble();

        System.out.println("Enter Tutor name: ");
        String Tutor = sc.nextLine();

        Tutor SelectedTutor = null;
        for(Account account : AccountList){
            if(account instanceof Tutor && account.getName().equals(Tutor)){
                SelectedTutor = (Tutor) account;
                break;
            }
        }

        Appointment newAppointment = new Appointment(Day,subject, time, SelectedTutor, this);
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


    public void MainMenu(ArrayList<Account> AccountList) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select menu: ");
        int choice = sc.nextInt();

        switch (choice){
            case 1:
                CreateAppointment(this,AccountList);
        }
    }
}

