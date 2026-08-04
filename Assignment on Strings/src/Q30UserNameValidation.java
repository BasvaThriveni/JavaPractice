import java.util.*;
public class Q30UserNameValidation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter user name:");
        String userName=sc.nextLine();
        if(userName.length()>=5 && !userName.contains(" ") && Character.isLetter(userName.charAt(0))){
            System.out.println("Valid User Name");
        }
        else{
            System.out.println("invalid user name");
        }
    }
}
