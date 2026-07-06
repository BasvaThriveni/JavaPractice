public class Operators {
    public static void main(String[] args){
        int a=20, b=30;
        //arithmetic operators
        System.out.println("add "+(a+b));
        System.out.println("sub "+(b-a));
        System.out.println("mul "+a*b);
        System.out.println("quotient "+a/b);
        System.out.println("reminder "+a%b);
        System.out.println("remove last digit "+a/10);
        System.out.println("get last digit "+a%10);
        //relational operators - to compare
        System.out.println(a>b);
        System.out.println(a>=b);
        System.out.println(a<b);
        System.out.println(a<=b);
        System.out.println(a==b);
        System.out.println(a!=b);

        //logical operators
        System.out.println(a>b && a!=b);
        System.out.println(a>b || a!=b);
        System.out.println(a<b && a!=b);
        System.out.println(!(a==b));
        //inc & dec operators
        System.out.println(a);//20
        System.out.println(++a);//21
        System.out.println(a);//21
        System.out.println(b);//30
        System.out.println(b++);//30
        System.out.println(b);//31
        //pre dec post dec
        System.out.println(a);//20
        System.out.println(--a);//19
        System.out.println(a);//19
        System.out.println(b);//30
        System.out.println(b--);//30
        System.out.println(b);//29
        //bit wise operator
        //instanceof operator - return boolean value
        String s = "hello";
        System.out.println(s instanceof String);//true
        System.out.println(s instanceof Object);//true
        //object class = parent class of all classes

    }
}
