import java.util.Scanner;
public class Q16_Skip5Multiples {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int i=1;
        do{
            if(i%5==0){
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }while(i<=50);
    }
}
