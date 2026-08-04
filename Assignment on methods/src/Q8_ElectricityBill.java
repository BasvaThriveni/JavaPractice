import java.util.Scanner;
public class Q8_ElectricityBill {
    static double calculateBill(double units){
        return units*8;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of units:");
        double units=sc.nextInt();
        double totalBill=calculateBill(units);//no need to create object for class since static
        System.out.println("Total bill:"+totalBill);

    }
}
