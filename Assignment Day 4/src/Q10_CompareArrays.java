import java.util.Scanner;
public class Q10_CompareArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of array 1:");
        int n1 = sc.nextInt();
        System.out.println("Enter length of array 2:");
        int n2 = sc.nextInt();
        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
        System.out.println("Enter array1 elements:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter array2 elements:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
        if(n1!=n2){
            System.out.println("Arrays are not equal");
            return;
        }
        for (int i = 0; i < n1; i++) {
            if (arr1[i] != arr2[i]) {
                System.out.println("Arrays are not equal");
                return;
            }
        }
        System.out.println("Arrays are equal");
    }
}
