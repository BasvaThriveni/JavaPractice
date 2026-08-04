import java.util.*;
class Bank{
    Scanner sc=new Scanner(System.in);
    String[] names=new String[10];
    long[] accountNos=new long[10];
    float[] balance=new float[10];
    int count=0;

    void createAccount(){
        System.out.println("Enter customer name");
        names[count]=sc.nextLine();
        System.out.println("Enter account number:");
        accountNos[count]=sc.nextLong();
        sc.nextLine();
        System.out.println("Enter current balance:");
        balance[count]=sc.nextFloat();
        sc.nextLine();
        count++;
    }
    void deposit(){
        System.out.println("Enter account no to deposit:");
        long no=sc.nextLong();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(no==accountNos[i]){
                found=true;
                System.out.println("enter amt to deposit:");
                int amt=sc.nextInt();
                balance[i]=balance[i]+amt;
                System.out.println("Successfully deposited");
                System.out.println("Current balance:"+balance[i]);
                break;
            }
        }
        if(!found){
            System.out.println("Id not found");
        }
    }
    void withdraw(){
        System.out.println("Enter account no to withdraw:");
        long no=sc.nextLong();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(no==accountNos[i]){
                found=true;
                System.out.println("Enter amount to withdraw");
                int amt=sc.nextInt();
                if(amt<=balance[i]){
                    balance[i]-=amt;
                    System.out.println("withdraw successfully");
                    System.out.println("Current balance:"+balance[i]);
                }
                else{
                    System.out.println("Insufficient balance");
                }
                break;
            }
        }
        if(!found){
            System.out.println("number not found");
        }
    }
    void checkBalance(){
        System.out.println("Enter account no to check balance:");
        long no=sc.nextLong();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(no==accountNos[i]){
                found=true;
                System.out.println("Current balance:"+balance[i]);
            }
        }
        if(!found){
            System.out.println("Number not found");
        }
    }
    void displayAccount(){
        for(int i=0;i<count;i++){
            System.out.println("\nCustomer name:"+names[i]);
            System.out.println("Account no:"+accountNos[i]);
            System.out.println("Balance:"+balance[i]);
        }

    }
}
public class MiniProjectBankManagementSystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Bank bank=new Bank();
        int option;
        do{
            System.out.println("\nEnter option:\n1.Create account\n2.Deposit\n3.Withdraw\n4.Check balance\n5.Display Account\n6.Exit");
            option=sc.nextInt();
            switch(option){
                case 1:
                    bank.createAccount();
                    break;
                case 2:
                    bank.deposit();
                    break;
                case 3:
                    bank.withdraw();
                    break;
                case 4:
                    bank.checkBalance();
                    break;
                case 5:
                    bank.displayAccount();
                    break;
                case 6:
                    System.out.println(".....Exiting....");
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }while(option!=6);
    }
}
