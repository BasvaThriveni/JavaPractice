import AccessModifiers.Exam;
public class Exa extends Exam{
    int c=20;
    public static void main(String[] args){
        Exa obj=new Exa();
        //System.out.println(obj.a); // error: a is not public in AccessModifiers.Exam; can't be accessed from outside package
        System.out.println(obj.c);
    }
}