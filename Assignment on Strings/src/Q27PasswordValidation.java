import java.util.*;
public class Q27PasswordValidation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
        String password=sc.nextLine();
        int upperCase=0;
        int lowerCase=0;
        int digits=0;
        if(password.length()>=8){
            for(int i=0;i<password.length();i++){
                char ch=password.charAt(i);
                if(Character.isDigit(ch)){
                    digits++;
                }
                if(Character.isUpperCase(ch)){
                    upperCase++;
                }
                if(Character.isLowerCase(ch)){
                    lowerCase++;
                }
            }
            if(digits>0 && lowerCase>0 && upperCase>0){
                System.out.println("Strong password");
            }
            else{
                System.out.println("Password must contain an uppercase, lowercase and a digit");
            }
        }
        else{
            System.out.println("Password should contain minimum 8 characters");
        }
    }
}
