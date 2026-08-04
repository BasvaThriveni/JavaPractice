public class Examples {
    public static void main(String[] args){
        AccessModifiers obj=new AccessModifiers();
        System.out.println(obj.a);
        //System.out.println(obj.b); error - b has private access
    }
}
