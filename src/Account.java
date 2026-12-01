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
                Account NewAccountAD = new Admin(UserName,LastName,name,Password);
                System.out.println("New Admin Account created");
                AccountList.add(NewAccountAD);
                break;
            case "Support Coordinator":
                Account NewAccountASC = new Academic_Support_Coordinator(name,LastName,UserName,Password);
                System.out.println("New Academic_Support_Coordinator Account created");
                AccountList.add(NewAccountASC);
                break;
            case "Tutor":
                Account NewAccountTutor = new Tutor(name,LastName,UserName,Password,Role);
                System.out.println("New Tutor Account created");
                AccountList.add(NewAccountTutor);
                break;
            case "Student":
                Account NewAccountStudent = new Student(name,LastName,UserName,Password);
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
    public static void Delete_Account(ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);
        //Displays accounts and allows selection
        for (int i =0;i<AccountList.size(); i++){
            System.out.print(i+":");
            AccountList.get(i).Display_Account();
        }
        System.out.println("Enter selection: ");
        int select = sc.nextInt();
        AccountList.remove(select);
    }

    public static void Change_password(ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);
        //Displays accounts and allows selection
        for (int i =0;i<AccountList.size(); i++){
            System.out.print(i+":");
            AccountList.get(i).Display_Account();
        }
        System.out.println("Enter selection: ");
        int select = sc.nextInt();
        System.out.println("Enter new password:");
        String NewPassword = sc.nextLine();
        AccountList.get(select).setPassword(NewPassword);
        System.out.println("New password has been updated.");
        AccountList.get(select).Display_Account();
    }

    public static void Tutor_Request( ArrayList<Account> AccountList){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter GPA: ");
        double GPA = sc.nextDouble();

        System.out.println("Enter First Name: ");
        String Fname = sc.nextLine();

        System.out.println("Enter Last Name: ");
        String Lname = sc.nextLine();

        System.out.println("Enter Subject: ");
        String subject = sc.nextLine();

        //Checks if they qualify
        if(GPA < 3.0){
            System.out.println("Request Denied.");
        }
        else
            System.out.println("Enter Username: ");
        String UserName = sc.nextLine();

        System.out.println("Enter Password: ");
        String Password = sc.nextLine();
        //Creates new object
        Account NewAccountTutor = new Tutor(Fname,Lname,UserName,Password,subject);
        System.out.println("Account created.");
        AccountList.add(NewAccountTutor);
    }

}
