import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class Main{
    public static void main(String[] args){
        //Saves Appointments
        ArrayList<Appointment> appointments = new ArrayList<>();

        //Account list
        ArrayList<Account> AccountList = new ArrayList<>();

        //Default Users
        Account NewAccount1 = new Admin("admin","1234","John","Admin");
        Account NewAccount2 = new Academic_Support_Coordinator("Support","2222","Joe", "Supports");
        Account NewAccount3 = new Tutor("Tutor","3333","Titi", "Detutor");
        Account NewAccount4 = new Student("Student","4444","Jane","Doe");
        AccountList.add(NewAccount1);
        AccountList.add(NewAccount2);
        AccountList.add(NewAccount3);
        AccountList.add(NewAccount4);

        //GUI
        SwingUtilities.invokeLater(() -> new GUI(AccountList, appointments));
    }
}