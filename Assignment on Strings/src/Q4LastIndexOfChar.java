import java.util.Scanner;
public class Q4LastIndexOfChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        String str=new String(s);
        System.out.println("Enter character");
        char c=sc.next().charAt(0);
        System.out.println("Last index of given character:"+str.lastIndexOf(c));
    }
}

