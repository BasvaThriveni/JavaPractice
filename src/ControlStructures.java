public class ControlStructures {
    public static void main(String[] args){
        for (int i=29; i>20;i--){
            System.out.println( "value of i is:"+i);
        }
        System.out.println("break statement");
        for(int i=29;i>20;i--){
            if(i==24){
                break;//comes out of loop
            }
            System.out.println("value of i is:"+i);
        }
        System.out.println("continue");
        for(int i=29;i>20;i--){
            if(i==24){
                continue;//skips
            }
            System.out.println("value of i is:"+i);
        }
    }
}
