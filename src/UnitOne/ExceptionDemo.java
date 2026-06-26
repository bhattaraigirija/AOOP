package UnitOne;

public class ExceptionDemo {
    public static void main(String[] args) {
        try{
            int a = 10/2;
            System.out.println(a);
            try {
                int[] arr = {3,4,5};
                System.out.println(arr[5]);
            }catch (ArrayIndexOutOfBoundsException e){
                System.out.println(e);
            }
        }catch(ArithmeticException e){
            System.out.println(e);
        }finally{
            System.out.println("finally block!!!");
        }

    }
}
