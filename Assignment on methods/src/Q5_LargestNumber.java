import java.util.Scanner;
public class Q5_LargestNumber {
    int largest(int a, int b){ //instance method. Accessible only on creating object of the class
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int n1=sc.nextInt();
        System.out.println("Enter b:");
        int n2=sc.nextInt();
        Q5_LargestNumber obj = new Q5_LargestNumber();
        int largest=obj.largest(n1,n2);
        System.out.println("Largest:"+largest);
    }
}
