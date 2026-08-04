import java.util.Scanner;
public class equals {
    public static void main(String[] args) {
        String s="Hello";
        String s1="Hello";
        String s2=new String("Hello");
        System.out.println(s==s1);//true (checks only address)
        System.out.println(s==s2);//false(not same address)
        System.out.println(s.equals(s2));//true (checks content)
    }
}
