import java.util.*;
class Rectangle{
    Scanner sc=new Scanner(System.in);
    float length;
    float breadth;
    float area;

    Rectangle(){
        System.out.println("Enter length:");
        this.length=sc.nextFloat();
        System.out.println("Enter width:");
        this.breadth=sc.nextFloat();
    }
    void rectangleArea(){
        area=length*breadth;
        System.out.println("Rectangle area:"+area);
    }
}
public class Q9Rectangle {
    public static void main(String[] args) {
        Rectangle rectangle=new Rectangle();
        rectangle.rectangleArea();
    }
}
