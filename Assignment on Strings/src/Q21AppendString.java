import java.util.*;
public class Q21AppendString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String str=sc.nextLine();
        StringBuilder sb1=new StringBuilder(str);
        sb1.append(" World");
        System.out.println(sb1);
    }
}
