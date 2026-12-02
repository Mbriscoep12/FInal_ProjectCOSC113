public class Appointment{
    private String Date;
    private String Subject;
    private String Time;
    private Tutor tutor;
    private String Comment = "";
    private Student student;

    //Making Appointments
    Appointment(String Date, String subject, String time, Tutor Tutor, Student student){
        //Setting Appointment values
        setDate(Date);
        setSubject(subject);
        setTime(time);
        this.tutor = Tutor;
        this.student = student;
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

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public Student getStudent() {
        return student;
    }

    public String getComment() {
        return Comment;
    }

    public void setComment(String comment) {
        Comment = comment;
    }

    //Returns appointment information as text (used by Appointment_Info and the GUI)
    public String Appointment_Details(){
        String TutorName = (tutor == null) ? "None" : tutor.getName();
        String StudentName = (student == null) ? "None" : student.getName();
        return "Appointment Date: "+ getDate() + " Subject: " + getSubject() + " Time: "+ getTime()
                + " Tutor: " + TutorName + " Student: " + StudentName + " Comment: " + getComment();
    }

    public boolean conflictsWith(Appointment other) {
        return getDate().equalsIgnoreCase(other.getDate())
                && CharSequence.compare(getTime(), other.getTime()) == 0;
    }
}
