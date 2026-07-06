import java.util.Scanner;
public class Q9_PasswordValidation {
    public static void main(String[] args){
        String valid_password="java@123";
        Scanner sc=new Scanner(System.in);
        System.out.print("enter password:");
        while(true){
            String password=sc.nextLine();
            if(valid_password.equals(password)){
                System.out.println("Login successful");
                break;
            }
            else{
                System.out.println("invalid login");
            }
        }

    }
}