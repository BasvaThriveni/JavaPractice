import java.util.Scanner;
public class MiniProject_BankManagementSystem {
    Scanner sc = new Scanner(System.in);
    String name;
    String address;
    long accountNumber;

    void createAccount() {
        System.out.println("Enter account holder name:");
        name = sc.nextLine();
        System.out.println("Account holder's address:");
        address = sc.nextLine();
        System.out.println("Account Number:");
        accountNumber = sc.nextLong();
        System.out.println("Account created successfully");
    }

    double deposit(double balance) {
        System.out.println("Enter amount to deposit");
        double amt = sc.nextDouble();
        balance += amt;
        System.out.println("Deposit successful");
        System.out.println("current balance:"+balance);
        return balance;
    }

    double withdraw(double balance) {
        System.out.println("Enter amount to withdraw:");
        double amt = sc.nextDouble();
        if (amt <= balance) {
            balance -= amt;
            System.out.println("Withdraw successful");
            System.out.println("Current balance:"+balance);
        } else {
            System.out.println("Insufficient balance");
        }
        return balance;
    }

    void checkBalance(double balance) {
        System.out.println("Current balance=" + balance);
    }

    int changePin(int oldPin, int newPin) {
        System.out.println("Enter old pin:");
        int pin = sc.nextInt();
        if (pin == oldPin) {
            System.out.println("Enter new pin:");
            newPin = sc.nextInt();
            System.out.println("Pin change successful");
        }
        else{
            System.out.println("Incorrect old pin");
        }
        return newPin;
    }
    void displayAccount(int newPin, double balance) {
        System.out.println("Account holder name:" + name);
        System.out.println("Account holder address: " + address);
        System.out.println("Account number:" + accountNumber);
        System.out.println("pin:" + newPin);
        System.out.println("Balance:" + balance);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MiniProject_BankManagementSystem obj = new MiniProject_BankManagementSystem();
        int op;
        double balance = 1000;
        int newPin=0; int oldPin = 1234;
        do {
            System.out.println("\n        MENU");
            System.out.println("========================");
            System.out.println("Bank Management System");
            System.out.println("========================");
            System.out.println("1.Create account\n2.deposit\n3.withdraw\n4.check Balance\n5.change pin\n6.Display Account\n7.exit");
            op = sc.nextInt();
            switch (op) {
                case 1:
                    obj.createAccount();
                    break;
                case 2:
                    balance = obj.deposit(balance);
                    break;
                case 3:
                    balance = obj.withdraw(balance);
                    break;
                case 4:
                    obj.checkBalance(balance);
                    break;
                case 5:
                    newPin = obj.changePin(oldPin, newPin);
                    break;
                case 6:
                    obj.displayAccount(newPin, balance);
                    break;
                case 7:
                    System.out.println("......Exiting.....");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
        while (op != 7);
    }
}
