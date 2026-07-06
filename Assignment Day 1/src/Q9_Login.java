import java.util.Scanner;
public class Q9_Login {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String valid_username="admin";
        String valid_password="java123";
        System.out.println("enter username");
        String username=sc.nextLine();
        System.out.println("Enter password");
        String password=sc.nextLine();
        if(valid_username.equals(username) && valid_password.equals(password)){
            System.out.println("Login successful");
        }
        else{
            System.out.println("invalid username or password");
        }
    }
}
