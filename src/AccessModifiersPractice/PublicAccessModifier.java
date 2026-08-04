package AccessModifiersPractice;
import AccessModifiers.Exam;
public class PublicAccessModifier {
    public static void main(String[] args) {
        Exam obj=new Exam();
        System.out.println(obj.e); // public in exam. So, accessible from anywhere

    }
}
