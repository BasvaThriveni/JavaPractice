import java.util.Scanner;
public class Q14_CricketScoreBoard {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] runs=new int[11];
        System.out.println("Enter runs scored by each player:");
        for(int i=0;i<11;i++){
            runs[i]=sc.nextInt();
        }
        int total_runs=0;
        for(int i=0;i<11;i++){
            total_runs+=runs[i];
        }
        System.out.println("Total runs scored by team:"+total_runs);
        int highest_runs=runs[0];
        int lowest_runs=runs[0];
        for(int i=1;i<11;i++){
            if(runs[i]>highest_runs){
                highest_runs=runs[i];
            }
            if(runs[i]<lowest_runs){
                lowest_runs=runs[i];
            }
        }
        System.out.println("Highest runs:"+highest_runs);
        System.out.println("Lowest runs:"+lowest_runs);

    }
}
