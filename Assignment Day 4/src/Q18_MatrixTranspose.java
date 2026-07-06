import java.util.Scanner;
public class Q18_MatrixTranspose {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter no.of columns:");
        int cols=sc.nextInt();
        int[][] arr=new int[rows][cols];
        int[][] transpose=new int[cols][rows];
        System.out.println("Enter array elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("Original matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Matrix transpose:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                transpose[j][i]=arr[i][j];
            }
            System.out.println();
        }
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}
