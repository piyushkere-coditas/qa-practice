public class LoginPage {
    private String username;
    private String password;

    public LoginPage(String name,String pass){
        this.username = name;
        this.password = pass;
    }

    public boolean login(String name,String pass){
        if(name == null || name.isEmpty() || !this.username.equals(name)){
            throw new IllegalArgumentException("Username is invalid");
        }
        if(pass == null || pass.isEmpty() || !this.password.equals(pass)){
            throw new IllegalArgumentException("Password is invalid");
        }

        return this.username.equals(name) && this.password.equals(pass);

    }

}

class LoginUtils{
    static void printResult(boolean status){
        if(status){
            System.out.println("Login successful");
        }else{
            System.out.println("Login Failed");
        }
    }
}

class LoginTest{
    public static void main(String[] args){
        LoginPage lp = new LoginPage("Piyush","abc@123");
        try{
            LoginUtils.printResult(lp.login("Pi","abc@123"));
        }
        catch(Exception e){
            System.out.println("Test execution failed "+ e.getMessage());
        }
        finally {
            System.out.println("Test Completed");
            System.out.println("Test Completed Done");
            System.out.println("Test Completed Done");
            System.out.println("Test Completed Done");
            System.out.println("Test Completed Done");
        }
    }
}