import java.util.*;
class BankAccount{
    Scanner sc=new Scanner(System.in);
    long accountNo;
    String customerName;
    float balance;


    BankAccount(){
        System.out.println("Enter account number:");
        this.accountNo=sc.nextLong();
        sc.nextLine();
        System.out.println("Customer name:");
        this.customerName=sc.nextLine();
        System.out.println("Balance:");
        this.balance=sc.nextFloat();
    }
    void deposit(){
        System.out.println("Enter amount to deposit:");
        float amount=sc.nextFloat();
        balance+=amount;
        System.out.println("Deposit successful");
        System.out.println("Current balance:"+balance);
    }
    void withdraw(){
        System.out.println("Enter amount to withdraw:");
        float withdrawAmount=sc.nextFloat();
        if(withdrawAmount<=balance){
            balance-=withdrawAmount;
            System.out.println("Withdraw successful");
            System.out.println("Current Balance:"+balance);
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    void display(){
        System.out.println("Customer Name:"+customerName);
        System.out.println("Account number:"+accountNo);
        System.out.println("Balance:"+balance);
    }
}
public class Q7BankAccount {
    public static void main(String[] args) {
        BankAccount bankAccount=new BankAccount();
        bankAccount.deposit();
        bankAccount.withdraw();
        bankAccount.display();
    }
}
