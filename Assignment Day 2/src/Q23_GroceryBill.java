import java.util.Scanner;
public class Q23_GroceryBill {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of products:");
        int n=sc.nextInt();
        int[] products=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("quantity of product "+(i+1)+":");
            products[i]=sc.nextInt();
        }
        int[] prices=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("enter price of product "+(i+1)+":");
            prices[i]=sc.nextInt();
        }
        int total_bill=0;
        for(int i=0;i<n;i++){
            System.out.println("total cost of product "+(i+1)+":"+(products[i])+"*"+(prices[i])+"="+(products[i]*prices[i]));
            total_bill+=(products[i]*prices[i]);
        }
        System.out.println("Total bill:"+total_bill);
    }

}
