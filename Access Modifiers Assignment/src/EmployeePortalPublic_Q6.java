import java.util.Scanner;
public class EmployeePortalPublic_Q6 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of employees:");
        int n=sc.nextInt();
        int[] ids=new int[n];
        String[] names=new String[n];
        String[] depts=new String[n];
        System.out.println("Enter id numbers:");
        for(int i=0;i<n;i++){
            ids[i]=sc.nextInt();
        }
        sc.nextLine();
        System.out.println("Enter names of employees:");
        for(int i=0;i<n;i++){
            names[i]=sc.nextLine();
        }
        System.out.println("Enter departments of employees:");
        for(int i=0;i<n;i++){
            depts[i]=sc.nextLine();
        }
        Q6_EmployeePortalPublic obj=new Q6_EmployeePortalPublic(ids,names,depts,n);
        System.out.println("Employee details:");
        for(int i=0;i<n;i++){
            System.out.println("Name:"+obj.names[i]+" Id:"+obj.ids[i]+" Dept:"+obj.depts[i]);
        }
    }
}
