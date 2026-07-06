import java.util.Scanner;
public class Q2_EvenNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter input number n:");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("Given input number "+n+" is even nuber");
        }
    }
}
