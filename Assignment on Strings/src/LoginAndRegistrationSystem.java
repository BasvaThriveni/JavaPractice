import java.util.*;
public class LoginAndRegistrationSystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("========Registration=======");
        System.out.println("Set your username:");
        String valid_username=sc.nextLine();
        char starting=valid_username.charAt(0);
        while(!Character.isLetter(starting)){
            System.out.println("Username must start with a letter, set again");
            valid_username=sc.nextLine();
        }
        System.out.println("Set your strong password");
        String valid_password=sc.nextLine();
        valid_password=valid_password.replace(" ","_");
        System.out.println("Set your email id:");
        String valid_email=sc.nextLine();
        while(!valid_email.endsWith("@gmail.com")){
            System.out.println("Invalid email, try again");
            valid_email=sc.nextLine();
        }
        StringBuilder sb=new StringBuilder();
        sb.append("\n=====Registration successful=====\n");
        sb.append("User name:").append(valid_username).append("\n");
        sb.append("password:").append(valid_password).append("\n");
        sb.append("Email:").append(valid_email).append("\n");
        System.out.println(sb);
        System.out.println("=====Login=====");
        System.out.println("Username:");
        String username=sc.nextLine();
        System.out.println("Password:");
        String password=sc.nextLine();
        if(username.equals(valid_username)&&password.equals(valid_password)){
            System.out.println("Login successful");
        }
        else{
            System.out.println("=====Forgot password?=====");
            System.out.println("Enter your email:");
            String email=sc.nextLine();
            if(email.equals(valid_email)){
                System.out.println("Password reset link sent to the entered mail");
            }
            else{
                System.out.println("Not registered");
            }
        }
    }
}
