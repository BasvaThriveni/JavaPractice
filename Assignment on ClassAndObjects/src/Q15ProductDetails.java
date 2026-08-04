import java.util.*;
class ProductDetails{
    Scanner sc=new Scanner(System.in);
    String name;
    int id;
    float price;

    ProductDetails(){
        System.out.println("\nEnter product name");
        this.name=sc.nextLine();
        System.out.println("Product id:");
        this.id=sc.nextInt();
        System.out.println("Product price:");
        this.price=sc.nextFloat();
    }
    void display(){
        System.out.println("\nProduct name:"+name);
        System.out.println("Product id:"+id);
        System.out.println("Product price:"+price);
    }
}
public class Q15ProductDetails {
    public static void main(String[] args) {
        ProductDetails p1=new ProductDetails();
        ProductDetails p2=new ProductDetails();
        ProductDetails p3=new ProductDetails();
        p1.display();
        p2.display();
        p3.display();
    }
}
