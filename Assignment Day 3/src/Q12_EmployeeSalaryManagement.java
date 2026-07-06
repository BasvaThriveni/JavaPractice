import java.util.Scanner;
public class Q12_EmployeeSalaryManagement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of employees");
        int n=sc.nextInt();
        int[] salaries=new int[n];
        System.out.println("Enter salaries of employees");
        for(int i=0;i<n;i++){
            salaries[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<n;i++){
            total+=salaries[i];
        }
        System.out.println("Total salary:"+total);
        double average=(double) total/n;
        System.out.println("Average salary:"+average);
        int highestSalary=salaries[0];
        int lowestSalary=salaries[0];
        for(int i=0;i<n;i++){
            if(salaries[i]>highestSalary){
                highestSalary=salaries[i];
            }
            if(salaries[i]<lowestSalary){
                lowestSalary=salaries[i];
            }
        }
        System.out.println("Highest salary:"+highestSalary);
        System.out.println("Lowest salary:"+lowestSalary);
    }
}
