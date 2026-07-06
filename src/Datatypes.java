import java.util.Scanner;
public class Datatypes {
    int a=20; //can't access directly, create object, this prints 20
    //int a; prints default value
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n:");
        //int n=sc.nextInt();
        //System.out.println(n);
        System.out.println("enter long l:");
        //Long l=sc.nextLong();
        //System.out.println(l);
        System.out.println("enter float f:");
        //float f = sc.nextFloat();
        //System.out.println(f);
        System.out.println("enter double d:");
        //Double d=sc.nextDouble();
        //System.out.println(d);
        //strings
        System.out.println("enter string s:");
        //String s=sc.next();
       // System.out.println(s);//read without spaces
        //String s=sc.nextLine();
        //System.out.println(s);//read with spaces
        //Char c=sc.next().charAt(0); //to read characters dynamically
        Datatypes obj=new Datatypes();
        System.out.println(obj.a); //this is instance variables
        
    }
}

