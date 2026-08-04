import java.util.Scanner;
public class Q9CheckPrefix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String s=sc.nextLine();
        System.out.println("Enter the prefix to check");
        String prefix=sc.nextLine();
        System.out.println("Starts with "+prefix+":"+s.startsWith(prefix));

    }
}
