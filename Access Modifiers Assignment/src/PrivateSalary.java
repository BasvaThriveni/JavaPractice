//Question 1: Employee Salary (private)
//Problem Statement
//A company stores employee salary information. Salary is confidential and should not be accessed directly from another class.
//Create an Employee class with:
//employeeId
//employeeName
//salary
//Make the salary variable private.
//Create another class and try to access the salary directly.
//Observe and explain the compiler error.
//Input
//Employee ID : 101
//Employee Name : Rahul
//Salary : 45000
//
//Expected Output
//Compilation Error
//
//salary has private access in Employee
import java.util.Scanner;
public class PrivateSalary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter employee Id:");
        int employeeId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter employee name");
        String employeeName=sc.nextLine();
        System.out.println("Enter emp Salary");
        int empSalary=sc.nextInt();
        Q1_EmployeeSalaryPrivate obj=new Q1_EmployeeSalaryPrivate(employeeId,employeeName,empSalary);
        //System.out.println(obj.empSalary);
    }
}
//output: /home/user/IdeaProjects/JavaPractice/Access Modifiers Assignment/src/PrivateSalary.java:13:31
//java: empSalary has private access in Q1_EmployeeSalaryPrivate