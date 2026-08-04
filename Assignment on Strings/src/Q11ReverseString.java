import java.util.Scanner;
public class Q11ReverseString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string to reverse:");
        String s=sc.nextLine();
        System.out.println("Reverse:");
        String reverse=new StringBuilder(s).reverse().toString();
        System.out.println(reverse);
    }
}
