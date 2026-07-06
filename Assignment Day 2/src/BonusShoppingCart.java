import java.util.Scanner;
public class BonusShoppingCart {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String[] productNames=new String[100];
        int[] productPrices=new int[100];
        int[] quantities=new int[100];
        int count=0;
        int total_bill=0;
        int discount=0;
        int final_bill=0;
        int option;
        do{
            System.out.println("=============\nShopping Cart\n=============");
            System.out.println("1.Add Product\n2.View Cart\n3.Calculate Bill\n4.Apply Discount\n5.Checkout\n6.Exit");
            option=sc.nextInt();
            switch(option){
                case 1:
                    char add='n';
                    do{
                        System.out.println("Enter product name:");
                        sc.nextLine();
                        String name=sc.nextLine();
                        productNames[count]=name;
                        System.out.println("Enter product price");
                        int price=sc.nextInt();
                        productPrices[count]=price;
                        System.out.println("enter product quantity:");
                        int quantity=sc.nextInt();
                        quantities[count]=quantity;
                        System.out.println("add another product: y/n");
                        add=sc.next().charAt(0);
                        count++;
                    }while((add=='y' || add=='Y') && count<100);
                    if(count==100){
                        System.out.println("Cart is full");
                    }
                    break;
                case 2:
                    for(int i=0;i<count;i++){
                        System.out.print("Product name:"+productNames[i]);
                        System.out.print(" Product price:"+productPrices[i]);
                        System.out.println(" Product quantity:"+quantities[i]);
                    }
                    break;
                case 3:
                    total_bill=0;
                    System.out.println("Calculating Bill");
                    for(int i=0;i<count;i++){
                        System.out.println(productNames[i]+":"+"₹"+productPrices[i]+" each * quantity "+quantities[i]+"="+"₹"+(productPrices[i]*quantities[i]));
                        total_bill+=(productPrices[i]*quantities[i]);
                    }
                    System.out.println("Total bill:"+total_bill);
                    break;
                case 4:
                    System.out.println("Enter Coupon code for Discount");
                    sc.nextLine();
                    String code=sc.nextLine();
                    if(total_bill>5000 && code.equals("SAVE100")){
                        discount=(total_bill/10)+100;
                        final_bill=total_bill-discount;
                    }
                    else if(total_bill>5000){
                        discount=(total_bill/10);
                        final_bill=total_bill-discount;
                    }
                    else if(code.equals("SAVE100") && total_bill<5000){
                        discount=100;
                        final_bill=total_bill-discount;
                    }
                    else{
                        System.out.println("No discount applicable");
                        final_bill=total_bill;
                    }
                    System.out.println("Final bill = "+ " ₹"+final_bill);
                    break;
                case 5:
                    System.out.println("Total no.of products:"+count);
                    System.out.println("Total bill:"+total_bill);
                    System.out.println("Discount amount:"+discount);
                    System.out.println("Final payable bill:"+final_bill);
                    System.out.println("Checking out");
                    break;
                case 6:
                    System.out.println("Exited");
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }while(option!=6);
    }
}
