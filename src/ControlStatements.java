import java.util.Scanner;
public class ControlStatements {
    public static void main(String[] args){
        int a=1500;
        //if
        System.out.println("if statements");
        if(a>1000){
            System.out.println("25% discount");
        }
        else{
            System.out.println("20% discount");
        }
        //nested if else
        System.out.println("nested if else");
        if(a>1000){
            System.out.println("25% discount");
        }
        else {
            if (a > 800) {
                System.out.println("20% discount");
            } else {
                System.out.println("15% discount");
            }

        }
        //if else ladder - multiple possibilities of output
        System.out.println("If else ladder");
        int b=200;
        if(b>500){
            System.out.println(" b is greater than 500");
        }
        else if(b>400){
            System.out.println(" b is greater than 400");
        }
        else if(b>300){
            System.out.println(" b is greater than 300");
        }
        else if(b>200){
            System.out.println(" b is greater than 200");
        }
        else if(b>100){
            System.out.println("b is greater than 100");
        }
        else{
            System.out.println(" b is less than or equal to 100");
        }
        //switch
        switch(b){
            case 100:
                System.out.println("value of b is 100");
                break;
            case 200:
                System.out.println("value of b is 200");
                break;
            case 300:
                System.out.println("value of b is 300");
                break;
            default:
                System.out.println("value of b is not 100,200,300");
        }
        }


}
