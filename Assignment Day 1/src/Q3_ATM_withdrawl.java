import java.util.Scanner;
public class Q3_ATM_withdrawl {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter account balance");
        float balance=sc.nextFloat();
        if(balance>1000){
            System.out.println("withdrawl allowed");
        }
        else{
            System.out.println("minimum balance required");
        }
    }
}
