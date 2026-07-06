import java.util.Scanner;
public class Q15_PinValid {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter ATM pin:");
        int valid_pin=1234;
        int i=1;
        while(i<=3){
            int pin=sc.nextInt();
            if(pin==valid_pin){
                System.out.println("Access granted");
                break;
            }
            System.out.println("Please try again");
            i++;
        }
        if(i>3){
            System.out.println("Card blocked");
        }
    }
}
