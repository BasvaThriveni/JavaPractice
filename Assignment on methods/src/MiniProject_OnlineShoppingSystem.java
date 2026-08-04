import java.util.Scanner;
public class MiniProject_OnlineShoppingSystem {
    Scanner sc=new Scanner(System.in);
    String[] products;
    double[] prices;
    int[] quantity;
    double discount;
    double couponDiscount;
    double finalBill;
    void addProduct(int n){
        products=new String[n];
        prices=new double[n];
        quantity=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter product name "+(i+1)+":");
            products[i]=sc.nextLine();
        }
        for(int i=0;i<n;i++){
            System.out.println("Enter quantity of "+products[i]);
            quantity[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.println("Price of each "+products[i]);
            prices[i]=sc.nextDouble();
        }
    }
    void viewProducts(int n){
        System.out.println("Name of the product\t\tPrice per each\t\tQuantity");
        for(int i=0;i<n;i++){
            System.out.println(products[i]+"\t\t\t\t\t\t"+prices[i]+"\t\t\t\t"+quantity[i]+"\t= Rs. "+(prices[i]*quantity[i]));
        }
    }
    double calculateBill(int n){
        double totalBill=0;
        for(int i=0;i<n;i++){
            totalBill+=(double) prices[i]*quantity[i];
        }
        return totalBill;
    }
    void applyDiscount(double totalBill,int n){
        sc.nextLine();
        System.out.println("Enter coupon code:");
        String coupon=sc.nextLine();
        finalBill=totalBill;
        if("SAVE100".equals(coupon)){
            couponDiscount=100;
            finalBill-=couponDiscount;
        }
        if(totalBill>5000){
            discount=totalBill*0.1;
            finalBill-=discount;
        }
        System.out.println("Total Bill = Rs. "+totalBill);
        System.out.println("Discount = Rs. "+discount);
        System.out.println("Coupon discount = Rs. "+couponDiscount);
        System.out.println("Final Bill = Rs. "+finalBill);
    }
    void checkout(){
        System.out.println("Checked out");
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        MiniProject_OnlineShoppingSystem obj=new MiniProject_OnlineShoppingSystem();
        System.out.println("Enter no.of products:");
        int  n=sc.nextInt();
        obj.addProduct(n);
        obj.viewProducts(n);
        double totalBill=obj.calculateBill(n);
        obj.applyDiscount(totalBill,n);
    }
}
