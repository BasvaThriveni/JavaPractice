import java.util.Scanner;
public class Q25_StudentResult {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of students:");
        int n=sc.nextInt();
        System.out.println("enter marks of each student:");
        int[] results=new int[n];
        for(int i=0;i<n;i++){
            results[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<n;i++){
            total+=results[i];
        }
        System.out.println("Total marks:"+total);
        double average=(double) total/n;
        System.out.println("Average marks:"+average);
        int highest=results[0];
        for(int i=0;i<n;i++){
            if(results[i]>highest){
                highest=results[i];
            }
        }
        System.out.println("Highest marks:"+highest);
    }
}
