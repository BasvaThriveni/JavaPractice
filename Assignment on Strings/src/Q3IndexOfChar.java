import java.util.Scanner;
public class Q3IndexOfChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        System.out.println("Enter character");
        char c=sc.next().charAt(0);
        System.out.println("Index of give character:"+s.indexOf(c));
    }
}
