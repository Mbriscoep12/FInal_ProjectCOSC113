public class Appointment {
    private String Date;
    private String Subject;
    private Double Time;

    //Making Appointments
    Appointment(String Date, String subject, Double time){
        //Setting Appointment dates
        setTime(time);
        switch (Date){
            case "Monday":
                setDate("Monday");
                System.out.println("Appointment set for Monday");
                break;
            case "Tuesday":
                setDate("Tuesday");
                System.out.println("Appointment set for Tuesday");
                break;
            case "Wednesday":
                setDate("Wednesday");
                System.out.println("Appointment set for Wednesday");
                break;
            case "Thursday":
                setDate("Thursday");
                System.out.println("Appointment set for Thursday");
                break;
            case "Friday":
              setDate("Friday");
                System.out.println("Appointment set for Friday");
                break;
            default:
                System.out.println("Appointments can't be made on the weekends");
        }
        //Sets the Subjects
        switch (subject){
            case "Math":
                setSubject("Math");
                break;
            case "Science":
                setSubject("Science");
                break;
            case "English":
                setSubject("English");
                break;
            default:
                System.out.println("Subject doesn't work");
        }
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
}

