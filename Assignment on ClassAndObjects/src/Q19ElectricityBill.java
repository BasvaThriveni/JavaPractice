import java.util.*;
class ElectricityBill{
    Scanner sc=new Scanner(System.in);
    String customerName;
    float units;
    int billingRate=8;
    ElectricityBill(){
        System.out.println("Enter customer name:");
        customerName=sc.nextLine();
        System.out.println("No.of unit consumed:");
        units=sc.nextFloat();
    }
    float calculateBill(){
        System.out.println("Customer name:"+customerName);
        System.out.println("Units consumed:"+units);
        System.out.println("Billing rate: ₹"+billingRate+" per unit");
        float totalBill=units*billingRate;
        return totalBill;
    }
}
public class Q19ElectricityBill {
    public static void main(String[] args) {
        ElectricityBill bill=new ElectricityBill();
        float totalBill=bill.calculateBill();
        System.out.println("Total Bill : ₹ "+totalBill);
    }
}
