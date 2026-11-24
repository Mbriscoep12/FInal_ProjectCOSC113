import jdk.jfr.DataAmount;

import java.util.ArrayList;
import java.util.Scanner;

public class Appointment{
    private String Date;
    private String Subject;
    private Double Time;
    private String Tutor;
    private String Comment;
    private String student;

    //Making Appointments
    Appointment(String Date, String subject, Double time, String Tutor, String Comment, String student){

        //Setting Appointment dates
        setDate(Date);
    }

    //Getters and Setters
    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public Double getTime() {
        return Time;
    }

    public void setTime(Double time) {
        Time = time;
    }

    //Displays appointment information
    public void Appointment_Info(){
        System.out.println("Appointment Date: "+ getDate() + " Subject: " + getSubject() + "Time"+ getTime());
    }

    public boolean conflictsWith(Appointment other) {
        //Remember to convert Double to string for time
        return getDate().equalsIgnoreCase(other.getDate())
                && Double.compare(getTime(), other.getTime()) == 0;
    }

    public void AppointmentCreation(ArrayList<Appointment> SetAppointments, ArrayList<Account> AccountList) {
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


}

