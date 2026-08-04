import java.util.Scanner;
public class Q13_EmployeeSalary {
    Scanner sc=new Scanner(System.in);
    String name;
    double salary;
    double bonus;
    void addEmployee(){
        System.out.println("Enter employee name to add:");
        name=sc.nextLine();
        System.out.println("Enter employee's basic salary:");
        salary=sc.nextDouble();
        System.out.println("Enter bonus of employee:");
        bonus=sc.nextDouble();
    }
    void displayEmployee(){
        System.out.println("Employee name:"+name);
        System.out.println("Employee salary:"+salary);
        System.out.println("Employee bonus:"+bonus);
    }
    void calculateEmployee(){
        double totalSalary=salary+bonus;
        System.out.println("Total salary of the employee:"+totalSalary);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Q13_EmployeeSalary obj = new Q13_EmployeeSalary();
        obj.addEmployee();
        obj.displayEmployee();
        obj.calculateEmployee();

    }
}