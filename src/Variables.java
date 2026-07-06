import java.util.Scanner;
class Hello{
    public void display(){
        System.out.println("static variable b from Variables public class, printed in another class Hello via display method");
        System.out.println(Variables.b);
    }
}
public class Variables {
    int a=20; //instance variable
    // can't access directly, create object, this prints 20
    //int a; prints default value
    static int b=30;
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Variables obj=new Variables();
        System.out.println(obj.a);
        //static variables
        System.out.println("static variable b:");
        System.out.println(b);
        Hello obj1=new Hello();
        obj1.display();
        //local variables
        int g=100; //local variables need to be initialized
        System.out.println(g);

    }

}
