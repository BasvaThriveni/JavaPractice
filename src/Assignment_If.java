import java.util.Scanner;
public class Assignment_If {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the amt to withdraw");
        int amt=sc.nextInt();
        int balance=2000;
        if(amt<=balance){
            System.out.println("Transaction allowed");
            System.out.println("withdraw "+amt);
        }
        else{
            System.out.println("insufficient balance");
        }
    }
}
