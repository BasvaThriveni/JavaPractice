package OOPs;
class Aa{
    void show(){
        System.out.println("Class A");
    }
}
class Bb extends Aa{
    void display(){
        System.out.println("Class B");
    }
}
class Cc extends Bb{
    void print(){
        System.out.println("Class C");
    }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
        Cc obj=new Cc();
        obj.show();
        obj.display();
        obj.print();
    }
}
