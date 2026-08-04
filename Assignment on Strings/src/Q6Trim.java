import java.util.Scanner;
public class Q6Trim {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String str=sc.nextLine();
        System.out.println(str.trim());
        //trims spaces front and back of string not middle
    }
}
