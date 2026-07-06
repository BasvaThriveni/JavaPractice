import java.util.Scanner;
public class Q17_SecondaryDiagonalSum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter no.of cols:");
        int cols=sc.nextInt();
        if(rows!=cols){
            System.out.println("Matrix must be square matrix to have diagonal");
            return;
        }
        int[][] arr=new int[rows][cols];
        System.out.println("Enter array elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        int sum=0;
        for(int i=0;i<rows;i++){
                sum+=arr[i][cols-1-i];
            }
        System.out.println("Secondary diagonal sum:"+sum);
    }
}
