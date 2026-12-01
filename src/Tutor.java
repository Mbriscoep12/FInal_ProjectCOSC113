import java.util.ArrayList;
import java.util.Scanner;

//Tutors should be able to list their subjects, availability, decline and accept appointments
public class Tutor extends Account  {
    private String Role= "Tutor";
    private String subject;
    ArrayList<Appointment> Appointments;

    //Tutor with subject
    Tutor(String username, String password, String Name, String Lastname, String subject) {
        super(username, password, Name, Lastname);
        setRole(Role);
        setSubject(subject);
    }

    //Tutor without subject
    Tutor(String username, String password, String Name, String Lastname) {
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
    public void CreateAppointment(Tutor tutor,ArrayList<Account> AccountList) {
        Scanner sc = new Scanner(System.in);

        String Day, subject;
        System.out.println("Enter Day: ");
        Day = sc.nextLine();

        System.out.println("Enter Subject: ");
        subject = sc.nextLine();

        System.out.println("Enter Time: ");
        Double time = sc.nextDouble();

        System.out.println("Enter Student name: ");
        String student = sc.nextLine();

        Student SelectedStudent = null;
        for(Account students: AccountList){
            if (students instanceof Student && students.getName().equals(student)){
                SelectedStudent = (Student) students;
                break;
            }
        }
        Appointment newAppointment = new Appointment(Day,subject, time, this, SelectedStudent);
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
                SelectedStudent.Appointments.add(newAppointment);
            }catch(NullPointerException e){
                System.out.println("Null pointer exception detected.");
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
