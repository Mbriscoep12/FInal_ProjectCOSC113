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

    public  void ChangeUserChangePass(){
        //Changes Username and Password
    }

    public void Display_Account(){
        System.out.println("Username: "+ getUsername()+ "Password: "+ getPassword() + "Name: "+ getName() + "Last Name: "+ getLastname());
    }

}
