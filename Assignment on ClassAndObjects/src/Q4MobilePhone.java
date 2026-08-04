import java.util.*;
class Mobile{
    Scanner sc=new Scanner(System.in);
    String[] brand;
    String[] RAM;
    String[] storage;
    float[] price;

    Mobile(int n){
        brand=new String[n];
        System.out.println("Enter brands:");
        for(int i=0;i<n;i++){
            brand[i]=sc.nextLine();
        }
        RAM=new String[n];
        System.out.println("Enter RAM of each phone:");
        for(int i=0;i<n;i++){
            RAM[i]=sc.nextLine();
        }
        System.out.println("Enter storage of each phone:");
        storage=new String[n];
        for(int i=0;i<n;i++){
            storage[i]=sc.nextLine();
        }
        System.out.println("Enter prices of each phone:");
        price=new float[n];
        for(int i=0;i<n;i++){
            price[i]=sc.nextFloat();
        }

    }
    void display(int n){
        for(int i=0;i<n;i++){
            System.out.println("Brand: "+brand[i]);
            System.out.println(" RAM: "+RAM[i]);
            System.out.println(" Storage: "+storage[i]);
            System.out.println(" Price: "+price[i]);
        }
    }
}
public class Q4MobilePhone {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of phones:");
        int n=sc.nextInt();
        Mobile mobile=new Mobile(n);
        mobile.display(n);
    }
}
