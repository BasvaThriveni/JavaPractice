package AccessModifiers;

public class Exam {
    protected int d=10; //accessible in same package and subclasses of other packages
    int a =20; //default access modifier - can access only in same package // instance variable : accessible only after creating object
    private static int c=20; // accessible only in same class - no need of object creation
    static int b=30; //accessible only in same class - no need of object creation
    public int e=40;
    public static void main(String[] args){
        Exam obj=new Exam();
        System.out.println(obj.d);
        System.out.println(obj.a);
    }
}
