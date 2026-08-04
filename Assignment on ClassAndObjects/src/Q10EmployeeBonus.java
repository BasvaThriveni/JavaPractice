import java.util.*;
class EmployeeBonus{
    Scanner sc=new Scanner(System.in);
    String employeeName;
    float salary;
    float bonus;

    EmployeeBonus(){
        System.out.println("Enter employee name:");
        this.employeeName=sc.nextLine();
        System.out.println("Enter salary");
        this.salary=sc.nextFloat();
    }
    void calculateBonus(){
        bonus=(float)0.1*salary;
        salary=salary+bonus;
    }
    void display(){
        System.out.println("Employee name:"+employeeName);
        System.out.println("Bonus:"+bonus);
        System.out.println("Salary:"+salary);

    }
}
public class Q10EmployeeBonus {
    public static void main(String[] args) {
        EmployeeBonus empBonus=new EmployeeBonus();
        empBonus.calculateBonus();
        empBonus.display();
    }
}
