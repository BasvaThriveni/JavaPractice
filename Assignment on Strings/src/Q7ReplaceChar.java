import java.util.Scanner;
public class Q7ReplaceChar {
    public static void main(String[] args) {
        System.out.println("Enter the string");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println("Replacing @ with 'a':"+str.replace('@','a'));
    }
}
