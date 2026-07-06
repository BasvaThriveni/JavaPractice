import java.util.Scanner;
public class Q11_2dArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter no.of columns:");
        int cols=sc.nextInt();
        int[][] arr=new int[rows][cols];
        System.out.println("Enter array elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("2D Array:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
