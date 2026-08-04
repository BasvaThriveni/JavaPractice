import java.util.Scanner;
public class TwoDArrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of rows:");
        int m=sc.nextInt();
        System.out.println("Enter no.of cols:");
        int n=sc.nextInt();
        int a[][]=new int[m][n];
        System.out.println("Enter array elements:");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                a[i][j]=sc.nextInt();
            }
        }
        //a[0][0]=10;
        //a[0][1]=20;
        //a[1][0]=30;
        //a[1][1]=40;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
