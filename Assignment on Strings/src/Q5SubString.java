import java.util.Scanner;
public class Q5SubString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        System.out.println("Enter index to start Substring:");
        int i=sc.nextInt();
        System.out.println("Enter index to stop before:");
        int e=sc.nextInt();
        System.out.println(s.substring(i,e));
    }
}
