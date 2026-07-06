import java.util.Scanner;
public class Q24_EmployeeSalary {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter no.of employees:");
        int n=sc.nextInt();
        int[] salaries=new int[n];
        System.out.println("enter salary of each employee:");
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
    }
}
