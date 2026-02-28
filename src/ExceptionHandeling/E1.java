package ExceptionHandeling;

public class E1 {
    static void main(String[] args) {
        int i,j,k=0;
        i=0;
        j=2;
        try{
            k=i/j;
            int[] arr = {1,2,3,4};
            System.out.println(arr[10]);
        }catch(ArithmeticException e){
            System.out.println("Undefined");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index");
        }catch(Exception e){
            System.out.println("Unknown Exception Occured");
        }finally {
            System.out.println("Unknown Exception Occured");
        }
    }
static {
    System.out.println("Hi this is starfish");
}
}
