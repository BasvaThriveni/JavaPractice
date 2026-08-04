import java.util.*;
class Employee{
    Scanner sc=new Scanner(System.in);
    int employeeId;
    String employeeName;
    String department;
    float salary;

    Employee(){
        System.out.println("Enter employee Id:");
        this.employeeId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter employee name:");
        this.employeeName=sc.nextLine();
        System.out.println("Enter employee department");
        this.department=sc.nextLine();
        System.out.println("Enter salary:");
        this.salary=sc.nextFloat();
    }
    void display(){
        System.out.println("Employee details");
        System.out.println("Employee Id:"+employeeId);
        System.out.println("Employee name:"+employeeName);
        System.out.println("Department:"+department);
        System.out.println("Salary:"+salary);
    }
}
public class Q2EmployeeManagement {
    public static void main(String[] args) {
        Employee emp=new Employee();
        emp.display();
    }
}
