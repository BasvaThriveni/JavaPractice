import java.util.Scanner;
public class Q12_ElectricityBill {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.of units consumed");
        int units=sc.nextInt();
        if(units>=0 && units<=100){
            System.out.println("Electricity bill: "+"₹ "+units*2);
        }
        else if(units>100 && units<=300){
            System.out.println("Electricity bill: "+"₹ "+units*3);
        }
        else if(units>300 && units<=500){
            System.out.println("Electricity bill: "+"₹ "+units*5);
        }
        else{
            System.out.println("Electricity bill: "+"₹ "+units*8);
        }
    }
}
