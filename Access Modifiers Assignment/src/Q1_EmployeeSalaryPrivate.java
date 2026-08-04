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
public class Q1_EmployeeSalaryPrivate {
    int employeeId;
    String employeeName;
    private int empSalary;

    Q1_EmployeeSalaryPrivate(int employeeId,String employeeName,int empSalary){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.empSalary=empSalary;
    }

    public static void main(String[] args) {
    }
}
