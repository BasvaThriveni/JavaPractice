import java.util.*;
class Circle{
    Scanner sc=new Scanner(System.in);
    float radius;
    float area;
    Circle(){
        System.out.println("Enter circle radius:");
        this.radius=sc.nextFloat();
    }
    void circleArea(){
        area=(float)3.14*radius*radius;
        System.out.println("Area:"+area);
    }
}
public class Q8Circle {
    public static void main(String[] args) {
        Circle circle=new Circle();
        circle.circleArea();
    }
}
