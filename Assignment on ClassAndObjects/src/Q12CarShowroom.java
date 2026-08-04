import com.sun.security.jgss.GSSUtil;

import java.util.*;
class CarShowroom{
    Scanner sc=new Scanner(System.in);
    String brand;
    String model;
    float mileage;
    float price;

    CarShowroom(){
        System.out.println("What is the brand?");
        this.brand=sc.nextLine();
        System.out.println("Model name?");
        this.model=sc.nextLine();
        System.out.println("Mileage per litre?");
        this.mileage=sc.nextFloat();
        System.out.println("Price of the car?");
        this.price=sc.nextFloat();
    }
    void display(){
        System.out.println("Brand:"+brand);
        System.out.println("Model:"+model);
        System.out.println("Mileage:"+mileage);
        System.out.println("Price:"+price);
    }
}

public class Q12CarShowroom {
    public static void main(String[] args) {
        CarShowroom car1=new CarShowroom();
        car1.display();
        CarShowroom car2=new CarShowroom();
        car2.display();
        CarShowroom car3=new CarShowroom();
        car3.display();
        CarShowroom car4=new CarShowroom();
        car4.display();
        CarShowroom car5=new CarShowroom();
        car5.display();

    }
}
