public class ExceptionExample {
    public static void main(String[] args) {
        try{
            System.out.println(20/0);
        }catch (StringIndexOutOfBoundsException e){
            System.out.println("Arithmetic exception");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array index out of bounds exception");
        }catch (Exception e){
            System.out.println("Exception");
        }finally{
            System.out.println("Finally block executed");
        }
    }
}
