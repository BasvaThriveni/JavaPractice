import java.util.Scanner;
public class CompareTo {
    public static void main(String[] args) {
        String s="Hello";
        String s1="Hellod";
        String s2=new String("Hello");
        String s3="hello";
        System.out.println(s.compareTo(s2));//0
        System.out.println(s.compareTo(s1));//-1
        //equalignorecase
        System.out.println(s.equalsIgnoreCase(s3));//true
    }
}
