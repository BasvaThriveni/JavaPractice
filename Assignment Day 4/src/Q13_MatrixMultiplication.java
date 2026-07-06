import java.util.Scanner;
public class Q13_MatrixMultiplication {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows of array1:");
        int r1=sc.nextInt();
        System.out.println("Enter cols of array1:");
        int c1=sc.nextInt();
        System.out.println("Enter rows of array2:");
        int r2=sc.nextInt();
        System.out.println("Enter cols of array2:");
        int c2=sc.nextInt();
        int[][] arr1=new int[r1][c1];
        int[][] arr2=new int[r2][c2];
        if(c1!=r2){
            System.out.println("Matrix multiplication not possible");
            return;
        }
        System.out.println("Enter array1 elements:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr1[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("Enter array2 elements:");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                arr2[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("Arrays multiplied:");
        int[][] result=new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                result[i][j]=0;
                for(int k=0;k<c1;k++){
                    result[i][j]=result[i][j]+arr1[i][k]*arr2[k][j];
                }
            }
            System.out.println();
        }
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
}
