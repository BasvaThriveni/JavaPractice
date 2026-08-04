package AccessModifiersPractice;
import AccessModifiers.Exam;
public class ProtectedAccessModifier extends Exam {
    public static void main(String[] args) {
        ProtectedAccessModifier obj=new ProtectedAccessModifier();
        System.out.println(obj.d);
    }
}