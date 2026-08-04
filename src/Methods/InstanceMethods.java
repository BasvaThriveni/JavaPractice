package Methods;

public class InstanceMethods {
    int add(){//instance method . Accessible only on creating object of this class in static method i.e main
        return 5+3;
    }
    public static void main(String[] args) {
        //int result=add(); // non static method add() can't be referenced from a static context i.e main()
        InstanceMethods obj=new InstanceMethods();
        int result=obj.add();
        System.out.println(result);

    }
}
