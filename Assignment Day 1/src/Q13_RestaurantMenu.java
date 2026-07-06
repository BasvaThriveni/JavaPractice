import java.util.Scanner;
public class Q13_RestaurantMenu {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice:\n1.Idli\n2.Dosa\n3.Poori\n4.Meals");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Selected item:Idli");
                break;
            case 2:
                System.out.println("selected item:Dosa");
                break;
            case 3:
                System.out.println("selected item:Poori");
                break;
            case 4:
                System.out.println("selected item:Meals");
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
    }
}
