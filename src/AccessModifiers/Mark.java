package AccessModifiers;

public class Mark {
    public static void main(String[] args) {
        Exam obj=new Exam();
        System.out.println(obj.a);//20 , instance variable, accessible because we created object
        System.out.println(obj.b); // 30 , static , no need of object
        //System.out.println(obj.c); // c has private access in AccessModifiers.Exam
        System.out.println(obj.d); // 10, protected
    }
}
