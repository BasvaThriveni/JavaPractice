import java.util.Scanner;
public class MiniProjectSmartATMConsoleApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int lastDeposit = 0;
        int lastWithdraw = 0;
        int option;
        do {
            System.out.println("=============\nATM MENU\n=============\n1.Check Balance\n2.Deposit\n3.Withdraw\n4.Mini Statement\n5.Exit");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Balance:" + "₹"+balance);
                    break;
                case 2:
                    System.out.print("enter amount to deposit:");
                    int amount = sc.nextInt();
                    if(amount>0){
                        balance += amount;
                        lastDeposit=amount;
                        System.out.println("updated balance:" + "₹"+balance);
                    }
                    else{
                        System.out.println("invalid amount");
                    }
                    break;
                case 3:
                    System.out.print("enter amount to withdraw:");
                    int withdraw_amt= sc.nextInt();
                    if(withdraw_amt<=0){
                        System.out.println("invalid amount");
                    }
                    else if (withdraw_amt <= balance) {
                        System.out.println("withdraw successful");
                        balance -= withdraw_amt;
                        lastWithdraw=withdraw_amt;
                        System.out.println("updated balance:" + "₹"+balance);
                    } else {
                        System.out.println("insufficient balance");
                    }
                    break;
                case 4:
                    System.out.println("Mini statement");
                    System.out.println("Last deposit amount:" + "₹"+lastDeposit);
                    System.out.println("last withdraw amount:" + "₹"+lastWithdraw);
                    System.out.println("current balance:" + "₹" + balance);
                    break;
                case 5:
                    System.out.println("Thank you for banking with us");
                    break;
                default:
                    System.out.println("invalid option");
                    break;
            }
        } while (option != 5);
        sc.close();
    }
}
