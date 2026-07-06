import java.util.Scanner;
public class Q12_MatrixAddition {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of rows in Array1:");
        int rows1=sc.nextInt();
        System.out.println("Enter no.of columns in Array1:");
        int cols1=sc.nextInt();
        System.out.println("Enter no.of rows in Array2:");
        int rows2=sc.nextInt();
        System.out.println("Enter no.of columns in Array2:");
        int cols2=sc.nextInt();
        int[][] arr1=new int[rows1][cols1];
        int[][] arr2=new int[rows2][cols2];
        int[][] add=new int[rows1][cols1];
        if(rows1!=rows2 || cols1!=cols2 || rows1==0 || rows2==0 || cols1==0 || cols2==0){
            System.out.println("Matrix addition not possible");
            return;
        }
        System.out.println("Enter array1 elements:");
        for(int i=0;i<rows1;i++){
            for(int j=0;j<cols1;j++){
                arr1[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("Enter array2 elements:");
        for(int i=0;i<rows2;i++){
            for(int j=0;j<cols2;j++){
                arr2[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        for(int i=0;i<rows1;i++){
            for(int j=0;j<cols1;j++){
                add[i][j]=arr1[i][j]+arr2[i][j];
            }
            System.out.println();
        }
        for(int i=0;i<rows1;i++){
            for(int j=0;j<cols1;j++){
                System.out.print(add[i][j]+" ");
            }
            System.out.println();
        }

    }
}
