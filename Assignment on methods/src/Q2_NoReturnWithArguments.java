import java.util.Scanner;
public class Q2_NoReturnWithArguments {
    static void printEmployee(String name, int id){
        System.out.println(name);
        System.out.println(id);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter employee name:");
        String name=sc.nextLine();
        System.out.println("Enter employee id:");
        int id = sc.nextInt();
        printEmployee(name,id);

    }
}
