import java.util.*;
public class Q22InsertCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
        String s=sc.nextLine();
        StringBuilder sb=new StringBuilder(s);
        System.out.println("Enter index to insert:");
        int i=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter char/String to insert:");
        String ins=sc.nextLine();
        sb.insert(i,ins);
        System.out.println(sb);
    }
}
