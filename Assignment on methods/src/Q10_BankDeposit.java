import java.util.Scanner;
public class Q10_BankDeposit {
    void deposit(double amt){
        System.out.println("Amount deposited Successfully");
        System.out.println("Deposited Amount:"+amt);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter amount to deposit");
        double amt=sc.nextDouble();
        Q10_BankDeposit obj=new Q10_BankDeposit();
        obj.deposit(amt);
    }
}
