import java.util.Scanner;
public class Q13_GroceryShopBill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of products purchased");
        int n=sc.nextInt();
        int[] products=new int[n];
        System.out.println("Enter prices of each product:");
        for(int i=0;i<n;i++){
            System.out.println("Price of product "+(i+1)+": ");
            products[i]=sc.nextInt();
        }
        int total_bill=0;
        for(int i=0;i<n;i++){
            total_bill+=products[i];
        }
        System.out.println("Total bill:"+total_bill);
        double average=(double) total_bill/n;
        System.out.println("average product price:"+average);
        int expensive=products[0];
        int cheapest=products[0];
        for(int i=0;i<n;i++){
            if(products[i]>expensive){
                expensive=products[i];
            }
            if(products[i]<cheapest){
                cheapest=products[i];
            }
        }
        System.out.println("Cost of expensive product:"+expensive);
        System.out.println("Cost of cheapest product:"+cheapest);
    }

}
