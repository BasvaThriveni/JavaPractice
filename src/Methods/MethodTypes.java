package Methods;

public class MethodTypes {
    static void sum(){//no return type, no argument
        System.out.println(32+54);
    }
    static void add(int a, int b){//no return type with arguments
        System.out.println(a+b);
    }
    static int addition(){//return type with no argument
        return 34+98;
    }
    static int plus(int c, int d){//with return type, with arguments
        return c+d;
    }

    public static void main(String[] args) {
        sum(); // no return type, no arguments
        add(8,6);// no return type, with arguments
        int result = addition(); //return  type, no arguments
        System.out.println(result);
        int res=plus(89,78);//with return type, with arguments
        System.out.println(res);


    }

}
