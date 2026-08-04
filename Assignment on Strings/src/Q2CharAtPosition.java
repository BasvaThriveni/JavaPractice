import java.util.Scanner;
public class Q2CharAtPosition {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s = sc.nextLine();
        String str=new String(s);
        System.out.println("Enter index");
        int i=sc.nextInt();
        System.out.println("character="+str.charAt(i));
    }
}
