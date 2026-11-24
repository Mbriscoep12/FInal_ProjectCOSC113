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

    //Account Creation
    Account(String username, String password, String Name, String Lastname){
        setUsername(username);
        setPassword(password);
        setName(Name);
        setLastname(Lastname);
    }



    public void ChangeUserChangePass(){
        //Changes Username and Password
    }

    public void Display_Account(){
        System.out.println("Username: "+ getUsername()+ " Password: "+ getPassword() + " Name: "+ getName() + " Last Name: "+ getLastname());
    }

    public static void Create_Account(ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);

        //Setting New Account values
        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter Last Name: ");
        String LastName = sc.nextLine();

        System.out.println("Enter Username: ");
        String UserName = sc.nextLine();

        System.out.println("Enter Password: ");
        String Password = sc.nextLine();

        System.out.println("Enter Role: ");
        String Role = sc.nextLine();

        //New Account Creation (Make sure this is only accessible to Admin)
        switch (Role){
            case "Admin":
                Account NewAccountAD = new Admin(UserName,LastName,name,Password,Role);
                System.out.println("New Admin Account created");
                AccountList.add(NewAccountAD);
                break;
            case "Support Coordinator":
                Account NewAccountASC = new Academic_Support_Coordinator(name,LastName,UserName,Password,Role);
                System.out.println("New Academic_Support_Coordinator Account created");
                AccountList.add(NewAccountASC);
                break;
            case "Tutor":
                Account NewAccountTutor = new Tutor(name,LastName,UserName,Password,Role);
                System.out.println("New Tutor Account created");
                AccountList.add(NewAccountTutor);
                break;
            case "Student":
                Account NewAccountStudent = new Student(name,LastName,UserName,Password,Role);
                System.out.println("New Student Account created");
                AccountList.add(NewAccountStudent);
                break;
            default:
                System.out.println("Invalid role.");
        }

        //Checks if there is any account space
//        for(int i = 0; i<AccountList.length;){
//            if (AccountList[i] == null) {
//                AccountList[i] = NewAccount;
//                System.out.println("Account successfully Created.");
//                break;
//            }
//        }
        try {
            for (Account account : AccountList) {
                account.Display_Account();
            }
        } catch (Exception e) {
            System.out.println("List ends here");
        }

    }

}
