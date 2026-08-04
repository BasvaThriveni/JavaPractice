package AccessModifiersPractice;
import AccessModifiers.Exam;
public class Exa {
    int e =20; //default access modifier, can be accessed only in same package // instance variable : accessible only after creating object
    private static int c=20; // accessible only in same class - no need of object creation
    static int b=30; //accessible only in same class - no need of object creation
    static int add(int a, int b){
        return a+b;
    }
    public static void main(String[] args){
        Exam obj=new Exam();
        //System.out.println(obj.a); //(default access modifier)error : a is not public in AccessModifiers.Exam, can't be accessed from outside package
        System.out.println(Math.pow(2,3));
        System.out.println(Math.sqrt(4));
        System.out.println(Math.max(2,3));
        System.out.println(add(8,6));
        System.out.println(c);
        //System.out.println(a); // can't access without obj creation
        System.out.println(b);
    }
}
