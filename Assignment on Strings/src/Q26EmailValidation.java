import java.util.*;
public class Q26EmailValidation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
        String str=sc.nextLine();
        if(str.contains("@gmail.com")){
            System.out.println("Valid email");
        }
        else{
            System.out.println("Invalid email id");
        }
    }
}
