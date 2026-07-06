import java.util.Scanner;
public class Q15_TemperatureAnalysis {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double[] temperatures=new double[7];
        System.out.println("Enter temperatures on each day:");
        for(int i=0;i<7;i++){
            temperatures[i]=sc.nextDouble();
        }
        double total=0;
        for(int i=0;i<7;i++){
            total+=temperatures[i];
        }
        double average=total/7;
        System.out.println("Average temperature in 7 days:"+average);
        double highest_temp=temperatures[0];
        double lowest_temp=temperatures[0];
        for(int i=0;i<7;i++){
            if(temperatures[i]>highest_temp){
                highest_temp=temperatures[i];
            }
            if(temperatures[i]<lowest_temp){
                lowest_temp=temperatures[i];
            }
        }
        System.out.println("Highest temperature:"+highest_temp);
        System.out.println("Lowest temperatures:"+lowest_temp);
    }
}
