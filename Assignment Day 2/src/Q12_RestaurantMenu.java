import java.util.Scanner;
public class Q12_RestaurantMenu {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        do {
            System.out.print("Enter your choice:\n1.Idli\n2.Biryani\n3.Dosa\n4.Meals\n5.Exit\n");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Selected item: Idli");
                    break;
                case 2:
                    System.out.println("selected item: Biryani");
                    break;
                case 3:
                    System.out.println("selected item: Dosa");
                    break;
                case 4:
                    System.out.println("selected item: Meals");
                    break;
                case 5:
                    System.out.println("exited");
                    break;
                default:
                    System.out.println("invalid choice");
            }
        } while(choice!=5);
    }
}
