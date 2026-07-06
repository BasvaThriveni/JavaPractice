import java.util.Scanner;
public class Q10_ATMPinValid {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int valid_pin=1234;
        int attempt=1;
        while(attempt<=3){
            System.out.print("Enter ATM pin:");
            int pin=sc.nextInt();
            if(valid_pin==pin){
                System.out.println("Access granted");
                return;
            }
            attempt++;
        }
        if(attempt>3){
            System.out.println("Card blocked");
        }
    }
}
