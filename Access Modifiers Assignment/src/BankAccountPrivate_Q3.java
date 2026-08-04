import java.util.Scanner;
public class BankAccountPrivate_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account number:");
        long number = sc.nextLong();
        sc.nextLine();
        System.out.println("Enter customer name:");
        String name = sc.nextLine();
        System.out.println("Enter account balance:");
        double balance = sc.nextDouble();
        Q3_BankAccountPrivate obj = new Q3_BankAccountPrivate(number, name, balance);
        //System.out.println(obj.balance);
    }
}