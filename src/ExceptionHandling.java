public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println("program started");
        System.out.println("statement1");
        System.out.println("statement2");
        try{
            System.out.println(2/0);
        }catch(ArithmeticException e){
            System.out.println("Exception caught:"+e.getMessage());
        }
        System.out.println("statement 3");
        System.out.println("Program ended");
    }
}
