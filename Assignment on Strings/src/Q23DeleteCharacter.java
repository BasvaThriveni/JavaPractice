import java.util.*;
public class Q23DeleteCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
        String s=sc.nextLine();
        StringBuilder sb=new StringBuilder(s);
        System.out.println("Enter starting index to delete from:");
        int i=sc.nextInt();
        System.out.println("Enter ending index to delete up to:");
        int j=sc.nextInt();
        sb.delete(i,j);
        System.out.println(sb);
    }
}
