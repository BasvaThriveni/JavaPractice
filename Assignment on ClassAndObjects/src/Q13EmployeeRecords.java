import java.util.*;
class EmployeeRecords{
    Scanner sc=new Scanner(System.in);
    int empId;
    String empName;
    String empDepartment;
    float empSalary;
    EmployeeRecords(){
        System.out.println("\nEnter employee Id:");
        this.empId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter employee Name:");
        this.empName=sc.nextLine();
        System.out.println("Employee department?");
        this.empDepartment=sc.nextLine();
        System.out.println("Enter employee salary:");
        this.empSalary=sc.nextFloat();
    }
    void display(){
        System.out.println("\nEmployee id:"+empId);
        System.out.println("Employee name:"+empName);
        System.out.println("Employee department:"+empDepartment);
        System.out.println("Employee salary:"+empSalary);
    }
}
public class Q13EmployeeRecords {
    public static void main(String[] args) {
        EmployeeRecords emp1=new EmployeeRecords();
        EmployeeRecords emp2=new EmployeeRecords();
        EmployeeRecords emp3=new EmployeeRecords();
        EmployeeRecords emp4=new EmployeeRecords();
        EmployeeRecords emp5=new EmployeeRecords();
        emp1.display();
        emp2.display();
        emp3.display();
        emp4.display();
        emp5.display();
    }
}
