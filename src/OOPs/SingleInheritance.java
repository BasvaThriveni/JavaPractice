package OOPs;

class A{
    public void show(){
        System.out.println("Class A");
    }
}
class B extends A{
    void display(){
        System.out.println("Class B");
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        B obj=new B();
        obj.show();// method in class A. Since B extends A, can access method from class B
        obj.display();
    }
}
