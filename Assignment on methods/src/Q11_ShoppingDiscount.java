import java.util.Scanner;
public class Q11_ShoppingDiscount {
    void calculateDiscount(double amount){
        double discount=0;
        double totalBill;
        if(amount>5000){
            discount=amount*(0.1);
        }
        totalBill=amount-discount;
        System.out.println("Original bill:"+amount);
        System.out.println("Discount:"+discount);
        System.out.println("Total bill:"+totalBill);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter original bill amount:");
        double amount=sc.nextDouble();
        Q11_ShoppingDiscount obj=new Q11_ShoppingDiscount();
        obj.calculateDiscount(amount);
    }
}
