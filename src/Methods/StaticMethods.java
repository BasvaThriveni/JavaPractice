package Methods;

public class StaticMethods {
    static int add(int a,int b){ // this line is called signature
        return a+b; // return statement is mandatory when datatype is mentioned in method definition
    }
    public static void main(String[] args){
        int result=add(8,6); //object creation not required for static methods
        System.out.println(result);
    }
}
