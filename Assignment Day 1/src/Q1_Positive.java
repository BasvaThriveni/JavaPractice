import java.util.Scanner;
public class Q1_Positive {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter input:");
        int n=sc.nextInt();
        if(n>0){
            System.out.println("The given number "+n+" is positive");
        }
    }
}
