import java.util.Scanner;
public class Q12_ATMSystem {
    Scanner sc=new Scanner(System.in);
    double deposit(double balance){
        double amt;
        System.out.println("Enter amount to deposit");
        amt=sc.nextDouble();
        balance+=amt;
        return balance;
    }
    double withdraw(double balance){
        System.out.println("Enter amount to withdraw");
        double amt=sc.nextDouble();
        if(amt<=balance){
            balance-=amt;
            System.out.println("withdraw successful");
            System.out.println("Current balance="+balance);
        }
        else{
            System.out.println("Insufficient balance");
        }
        return balance;
    }
    void checkBalance(double balance){
        System.out.println("Current balance:"+balance);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double currentBalance=1000;
        int op;
        Q12_ATMSystem obj=new Q12_ATMSystem();
        do{
            System.out.println("Select option:\n=======MENU======\n1.Deposit\n2.Withdraw\n3.CheckBalance\n4.Exit");
            op=sc.nextInt();
            switch(op){
                case 1:
                    currentBalance=obj.deposit(currentBalance);
                    System.out.println("Deposit successful");
                    System.out.println("current balance:"+currentBalance);
                    break;
                case 2:
                    currentBalance=obj.withdraw(currentBalance);
                    break;
                case 3:
                    obj.checkBalance(currentBalance);
                    break;
                case 4:
                    System.out.println("......Exiting.....");
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
        while(op!=4);
    }
}
