import java.util.Scanner;
public class Q15_SumOfEachCol {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows of array:");
        int rows=sc.nextInt();
        System.out.println("Enter cols of array:");
        int cols=sc.nextInt();
        int[][] arr=new int[rows][cols];
        System.out.println("Enter array elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        int sum=0;
        for(int j=0;j<cols;j++){
            sum=0;
            for(int i=0;i<rows;i++){
                sum+=arr[i][j];
            }
            System.out.println("Sum of col "+(j+1)+":"+sum);
        }
    }

}
