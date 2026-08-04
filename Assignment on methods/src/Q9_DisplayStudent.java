import java.util.Scanner;
public class Q9_DisplayStudent {
    void displayStudent(String name, String course){
        System.out.println("Name:"+name);
        System.out.println("Course:"+course);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name:");
        String name=sc.nextLine();
        System.out.println("Enter course:");
        String course=sc.nextLine();
        Q9_DisplayStudent obj=new Q9_DisplayStudent();
        obj.displayStudent(name, course);
    }
}
