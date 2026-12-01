import java.util.*;
//Admin should have full Account control
public class Admin extends Account {
    private String Role = "Admin";
    //Admin Account Creation
    Admin(String username, String password, String Name, String Lastname) {
        super(username, password, Name, Lastname);
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

//    public static void Create_Account(ArrayList<Account> AccountList){
//        Scanner sc = new Scanner(System.in);
//
//        //Setting New Account values
//        System.out.println("Enter name: ");
//        String name = sc.nextLine();
//
//        System.out.println("Enter Last Name: ");
//        String LastName = sc.nextLine();
//
//        System.out.println("Enter Username: ");
//        String UserName = sc.nextLine();
//
//        System.out.println("Enter Password: ");
//        String Password = sc.nextLine();
//
//        System.out.println("Enter Role: ");
//        String Role = sc.nextLine();
//
//        //New Account Creation (Make sure this is only accessible to Admin)
//        switch (Role){
//            case "Admin":
//                Account NewAccountAD = new Admin(name,LastName,UserName,Password);
//                System.out.println("New Admin Account created");
//            case "Support Coordinator":
//                Account NewAccountASC = new Academic_Support_Coordinator(name,LastName,UserName,Password);
//                System.out.println("New Academic_Support_Coordinator Account created");
//            case "Tutor":
//                Account NewAccountTutor = new Tutor(name,LastName,UserName,Password,Role);
//                System.out.println("New Tutor Account created");
//            case "Student":
//                Account NewAccountStudent = new Student(name,LastName,UserName,Password);
//                System.out.println("New Student Account created");
//            default:
//                System.out.println("Invalid role.");
//        }
//
//        //Checks if there is any account space
////        for(int i = 0; i<AccountList.length;){
////            if (AccountList[i] == null) {
////                AccountList[i] = NewAccount;
////                System.out.println("Account successfully Created.");
////                break;
////            }
////        }
//        try {
//            for (Account account : AccountList) {
//                account.Display_Account();
//            }
//        } catch (Exception e) {
//            System.out.println("List ends here");
//            Create_Account(AccountList);
//        }
//    }
//

    public void MainMenu(ArrayList<Account> AccountList) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select menu: ");

        int choice = sc.nextInt();

        switch (choice){
            case 1:
                Account.Create_Account(AccountList);
            case 2:
                Account.Delete_Account(AccountList);
            case 3:
                Account.Change_password(AccountList);
        }

    }
}
