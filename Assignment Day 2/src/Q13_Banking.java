import java.util.Scanner;
public class Q13_Banking {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("Enter choice:\n1.Deposit\n2.Withdraw\n3.Balance\n4.Exit");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("deposit");
                    break;
                case 2:
                    System.out.println("withdraw");
                    break;
                case 3:
                    System.out.println("balance");
                    break;
                case 4:
                    System.out.println("exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }while(choice!=4);
        sc.close();
    }
}
