import java.util.ArrayList;
import java.util.Scanner;

//Class that handles accounts
public class Account {

    private String Username;
    private String Password;

    private String Name;
    private String Lastname;

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getLastname() {
        return Lastname;
    }

    public void setLastname(String lastname) {
        Lastname = lastname;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    //Overridden by Admin, Tutor, Student, and Support Coordinator
    public String getRole() {
        return "Account";
    }

    //Account Creation
    Account(String username, String password, String Name, String Lastname){
        setUsername(username);
        setPassword(password);
        setName(Name);
        setLastname(Lastname);
    }

    public void ChangeUserChangePass(ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);
        //Displays accounts and allows selection
        for (int i =0;i<AccountList.size(); i++){
            System.out.print(i+":");
            AccountList.get(i).Display_Account();
        }
        System.out.println("Enter selection: ");
        int select = Integer.parseInt(sc.nextLine());
        System.out.println("Enter new Username.");
        String NewUsername = sc.nextLine();
        AccountList.get(select).setUsername(NewUsername);
        System.out.println("New username has been updated.");
        AccountList.get(select).Display_Account();
    }

    //Returns account information as text (used by Display_Account and the GUI)
    public String Account_Info(){
        return "Username: "+ getUsername()+ " Password: "+ getPassword() + " Name: "+ getName() + " Last Name: "+ getLastname() + " Role: " + getRole();
    }

    public void Display_Account(){
        System.out.println(Account_Info());
    }

    //Makes a new account for a role
    public static Account Make_Account(String Role, String UserName, String Password, String name, String LastName){
        return switch (Role) {
            case "Admin" -> new Admin(UserName, Password, name, LastName);
            case "Support Coordinator" -> new Academic_Support_Coordinator(UserName, Password, name, LastName);
            case "Tutor" -> new Tutor(UserName, Password, name, LastName);
            case "Student" -> new Student(UserName, Password, name, LastName);
            default -> null;
        };
    }

}