import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Objects;


public class GUI extends JFrame {
    ArrayList<Account> AccountList;
    ArrayList<Appointment> Appointments;
    Account LoggedIn = null;

    //Login fields
    JTextField UsernameF = new JTextField(15);
    JPasswordField PasswordF = new JPasswordField(15);
    JTextArea Output = new JTextArea(15, 50);

    GUI(ArrayList<Account> AccountList, ArrayList<Appointment> Appointments){
        super("Tutoring System");
        this.AccountList = AccountList;
        this.Appointments = Appointments;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        Output.setEditable(false);
        LoginScreen();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void LoginScreen(){
        LoggedIn = null;
        UsernameF.setText("");
        PasswordF.setText("");

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.add(new JLabel("Enter Username: "));
        panel.add(UsernameF);
        panel.add(new JLabel("Enter Password: "));
        panel.add(PasswordF);

        JButton LoginButton = new JButton("Login");
        LoginButton.addActionListener(e -> Login());
        panel.add(new JLabel());
        panel.add(LoginButton);

        SetScreen(panel);
    }

    //Login System
    public void Login(){
        String Username = UsernameF.getText();
        String Password = new String(PasswordF.getPassword());

        //Checks if password or username is correct
        for (Account account: AccountList){
            if(account.getUsername().equals(Username)){
                if(account.getPassword().equals(Password)){
                    LoggedIn = account;
                }
            }
        }
        if (LoggedIn != null){
            MainScreen();
        }
        else{
            JOptionPane.showMessageDialog(this, "Invalid combo.");
        }
    }

    //Menu screen, buttons depend on the role
    public void MainScreen(){
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("User signed in: " + LoggedIn.getUsername() + " (" + LoggedIn.getRole() + ")"), BorderLayout.NORTH);
        panel.add(new JScrollPane(Output), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout());
        if (LoggedIn instanceof Admin){
            AddButton(buttons, "Create Account", this::CreateAccount);
            AddButton(buttons, "Delete Account", this::DeleteAccount);
            AddButton(buttons, "Change Password", this::ChangePassword);
            AddButton(buttons, "View Accounts", this::ShowAccounts);
            AddButton(buttons, "View Appointments", () -> ShowAppointments(Appointments));
        }
        else if (LoggedIn instanceof Academic_Support_Coordinator){
            AddButton(buttons, "Create Appointment", this::CreateAppointment);
            AddButton(buttons, "Tutor Request", this::TutorRequest);
            AddButton(buttons, "View Appointments", () -> ShowAppointments(Appointments));
        }
        else if (LoggedIn instanceof Tutor){
            AddButton(buttons, "Create Appointment", this::CreateAppointment);
            AddButton(buttons, "My Appointments", () -> ShowAppointments(((Tutor) LoggedIn).Appointments));
        }
        else if (LoggedIn instanceof Student){
            AddButton(buttons, "Create Appointment", this::CreateAppointment);
            AddButton(buttons, "My Appointments", () -> ShowAppointments(((Student) LoggedIn).Appointments));
            AddButton(buttons, "Leave Comment", this::LeaveComment);
        }
        AddButton(buttons, "Logout", this::LoginScreen);
        panel.add(buttons, BorderLayout.SOUTH);

        Output.setText("");
        SetScreen(panel);
    }


    public void SetScreen(JPanel panel){
        setContentPane(panel);
        revalidate();
        repaint();
        pack();
    }

    public void AddButton(JPanel panel, String Text, Runnable Action){
        JButton button = new JButton(Text);
        button.addActionListener(e -> Action.run());
        panel.add(button);
    }

    //Shows a form, returns true if OK was pressed
    public boolean Ask(String Title, Object[] Fields){
        return JOptionPane.showConfirmDialog(this, Fields, Title, JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION;
    }

    //Lists accounts and returns the selected account
    public int ChooseAccount(String Title){
        //Converts Objecet inforamtion to string
        String[] Options = new String[AccountList.size()];
        for (int i = 0; i < Options.length; i++){
            Options[i] = i + ": " + AccountList.get(i).Account_Info();
        }
        String Choice = (String) JOptionPane.showInputDialog(this, "Select account:", Title,
                JOptionPane.QUESTION_MESSAGE, null, Options, Options[0]);
        if (Choice == null){
            return -1;
        }
        return Integer.parseInt(Choice.substring(0, Choice.indexOf(":")));
    }

    //Admin
    public void CreateAccount(){
        //Input Fields
        JTextField Name = new JTextField();
        JTextField LastName = new JTextField();
        JTextField UserName = new JTextField();
        JTextField Password = new JTextField();
        JComboBox<String> Role = new JComboBox<>(new String[]{"Admin", "Support Coordinator", "Tutor", "Student"});
        //Error Handling
        Object[] Fields = {"Enter name: ", Name, "Enter Last Name: ", LastName, "Enter Username: ", UserName,
                "Enter Password: ", Password, "Enter Role: ", Role};
        if (!Ask("Create Account", Fields)){
            return;
        }
        if (UserName.getText().isEmpty() || Password.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Username and password are required.");
            return;
        }
        for (Account account : AccountList){
            if (account.getUsername().equals(UserName.getText())){
                JOptionPane.showMessageDialog(this, "Username already exists.");
                return;
            }
        }

        Account NewAccount = Account.Make_Account((String) Objects.requireNonNull(Role.getSelectedItem()), UserName.getText(),
                Password.getText(), Name.getText(), LastName.getText());
        AccountList.add(NewAccount);
        ShowAccounts();
        JOptionPane.showMessageDialog(this, "New " + Role.getSelectedItem() + " Account created");
    }

    public void DeleteAccount(){
        int select = ChooseAccount("Delete Account");
        if (select == -1){
            return;
        }
        if (AccountList.get(select) == LoggedIn){
            JOptionPane.showMessageDialog(this, "You can't delete the account you are signed in with.");
            return;
        }
        AccountList.remove(select);
        ShowAccounts();
    }

    public void ChangePassword(){
        int select = ChooseAccount("Change Password");
        if (select == -1){
            return;
        }
        String NewPassword = JOptionPane.showInputDialog(this, "Enter new password:");
        if (NewPassword == null || NewPassword.isEmpty()){
            return;
        }
        AccountList.get(select).setPassword(NewPassword);
        ShowAccounts();
        JOptionPane.showMessageDialog(this, "New password has been updated.");
    }

    public void ShowAccounts(){
        Output.setText("");
        for (Account account : AccountList){
            Output.append(account.Account_Info() + "\n");
        }
    }

    //Support Coordinator
    public void TutorRequest(){
        JTextField GPA = new JTextField();
        JTextField Fname = new JTextField();
        JTextField Lname = new JTextField();
        JTextField Subject = new JTextField();
        JTextField UserName = new JTextField();
        JTextField Password = new JTextField();

        Object[] Fields = {"Enter GPA: ", GPA, "Enter First Name: ", Fname, "Enter Last Name: ", Lname,
                "Enter Subject: ", Subject, "Enter Username: ", UserName, "Enter Password: ", Password};
        if (!Ask("Tutor Request", Fields)){
            return;
        }

        double GPAValue;
        try {
            GPAValue = Double.parseDouble(GPA.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "GPA must be a number.");
            return;
        }

        //Checks if they qualify
        if (GPAValue < 3.0){
            JOptionPane.showMessageDialog(this, "Request Denied.");
            return;
        }
        for (Account account : AccountList){
            if (account.getUsername().equals(UserName.getText())){
                JOptionPane.showMessageDialog(this, "Username already exists.");
                return;
            }
        }
        Account NewAccountTutor = new Tutor(UserName.getText(), Password.getText(), Fname.getText(), Lname.getText(), Subject.getText());
        AccountList.add(NewAccountTutor);
        JOptionPane.showMessageDialog(this, "Account created.");
    }

    //Used by Support Coordinator, Tutor and Student
    public void CreateAppointment(){

        JComboBox<String> Day = new JComboBox<>(new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"});
        JTextField Subject = new JTextField();

        //Time dropdown
        String[] TimeRange = {"9:00am","10:00am","11:00am","12:00pm","1:00pm","2:00pm","3:00pm","4:00pm","5:00pm"};
        JComboBox<String> Time = new JComboBox<>(TimeRange);

        JComboBox<String> TutorBox = new JComboBox<>();
        JComboBox<String> StudentBox = new JComboBox<>();
        ArrayList<Tutor> Tutors = new ArrayList<>();
        ArrayList<Student> Students = new ArrayList<>();
        //Account Parsing
        for (Account account : AccountList){
            if (account instanceof Tutor){
                Tutors.add((Tutor) account);
                TutorBox.addItem(account.getName() + " " + account.getLastname());
            }
            if (account instanceof Student){
                Students.add((Student) account);
                StudentBox.addItem(account.getName() + " " + account.getLastname());
            }
        }
        if (Tutors.isEmpty() || Students.isEmpty()){
            JOptionPane.showMessageDialog(this, "Tutor or Student not found.");
            return;
        }

        //Students pick a tutor, tutors pick a student, coordinators pick both
        ArrayList<Object> Fields = new ArrayList<>();
        Fields.add("Enter Day: ");
        Fields.add(Day);
        Fields.add("Enter Time: ");
        Fields.add(Time);
        Fields.add("Enter Subject: ");
        Fields.add(Subject);
        if (!(LoggedIn instanceof Tutor)){
            Fields.add("Enter Tutor: ");
            Fields.add(TutorBox);
        }
        if (!(LoggedIn instanceof Student)){
            Fields.add("Enter Student: ");
            Fields.add(StudentBox);
        }
        if (!Ask("Create Appointment", Fields.toArray())){
            return;
        }

        String SelectedDay = (String) Day.getSelectedItem();
        String TimeValue = TimeRange[Time.getSelectedIndex()];

        Tutor SelectedTutor;
        Student SelectedStudent;
        if (LoggedIn instanceof Tutor){
            SelectedTutor = (Tutor) LoggedIn;
        }
        else{
            SelectedTutor = Tutors.get(TutorBox.getSelectedIndex());
        }
        if (LoggedIn instanceof Student){
            SelectedStudent = (Student) LoggedIn;
        }
        else{
            SelectedStudent = Students.get(StudentBox.getSelectedIndex());
        }

        Appointment newAppointment = new Appointment(SelectedDay, Subject.getText(), TimeValue, SelectedTutor, SelectedStudent);
        boolean conflict = false;
        for (Appointment existing : Appointments) {
            if (existing.conflictsWith(newAppointment)) {
                conflict = true;
                break;
            }
        }
        if (conflict) {
            JOptionPane.showMessageDialog(this, "Appointment wasn't made (time slot already taken).");
        } else {
            //Adds to tutor and Student
            Appointments.add(newAppointment);
            SelectedTutor.Appointments.add(newAppointment);
            SelectedStudent.Appointments.add(newAppointment);
            JOptionPane.showMessageDialog(this, Appointments.size() == 1
                    ? "First appointment made."
                    : "Appointment has been set.");
        }
    }

    public void ShowAppointments(ArrayList<Appointment> List){
        Output.setText("");
        for (Appointment appointment : List){
            Output.append(appointment.Appointment_Details() + "\n");
        }
        if (List.isEmpty()){
            Output.setText("No appointments.");
        }
    }

    //Students and Tutors
    public void LeaveComment(){
        ArrayList<Appointment> List = ((Student) LoggedIn).Appointments;
        if (List.isEmpty()){
            JOptionPane.showMessageDialog(this, "No appointments.");
            return;
        }
        String[] Options = new String[List.size()];
        for (int i = 0; i < Options.length; i++){
            Options[i] = i + ": " + List.get(i).Appointment_Details();
        }
        String Choice = (String) JOptionPane.showInputDialog(this, "Select appointment:", "Leave Comment",
                JOptionPane.QUESTION_MESSAGE, null, Options, Options[0]);
        if (Choice == null){
            return;
        }
        String Comment = JOptionPane.showInputDialog(this, "Enter comment:");
        if (Comment == null){
            return;
        }
        List.get(Integer.parseInt(Choice.substring(0, Choice.indexOf(":")))).setComment(Comment);
        ShowAppointments(List);
    }
}
