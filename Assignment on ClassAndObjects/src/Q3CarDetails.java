import java.util.*;
class Car{
    Scanner sc=new Scanner(System.in);
    String brand;
    String model;
    String color;
    Float price;

    Car(){
        System.out.println("Enter brand:");
        this.brand=sc.nextLine();
        System.out.println("Enter model");
        this.model=sc.nextLine();
        System.out.println("Enter color:");
        this.color=sc.nextLine();
        System.out.println("Enter price");
        this.price=sc.nextFloat();
    }
    void display(){
        System.out.println("Car details");
        System.out.println("Model:"+model);
        System.out.println("Brand:"+brand);
        System.out.println("Color:"+color);
        System.out.println("Price:"+price);
    }

}
public class Q3CarDetails {
    public static void main(String[] args) {
        Car car=new Car();
        car.display();
    }
}
