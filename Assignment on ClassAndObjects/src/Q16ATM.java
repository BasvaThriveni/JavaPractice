import java.util.*;
class ATM{
    Scanner sc=new Scanner(System.in);
    float balance;
    ATM(){
        System.out.println("Enter current balance:");
        this.balance=sc.nextFloat();
    }
    void deposit(float amount){
        balance+=amount;
        System.out.println("Deposit successful");
        System.out.println("Current Balance:"+balance);
    }
    void withdraw(float amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("Withdraw successful");
            System.out.println("Current balance:"+balance);
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    void checkBalance(){
        System.out.println("Total Balance in account now:"+balance);
    }
}
public class Q16ATM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ATM atm=new ATM();
        System.out.println("Enter amount to deposit");
        float depAmount=sc.nextFloat();
        atm.deposit(depAmount);
        System.out.println("Enter amount to withdraw:");
        float withdrawAmount=sc.nextFloat();
        atm.withdraw(withdrawAmount);
        atm.checkBalance();
    }
}
