import java.util.Scanner;
public class Q15_GuessNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int valid_num=25;
        int num;
        do{
            System.out.println("Guess the number:");
            num=sc.nextInt();
            if(num==valid_num){
                System.out.println("Congratulations");
            }
        }while(num!=valid_num);
    }
}
