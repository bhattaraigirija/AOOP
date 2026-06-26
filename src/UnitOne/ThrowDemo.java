package UnitOne;

public class ThrowDemo {
    public static void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Cannot Vote!!!");
        }else{
            System.out.println("Can Vote!!!");
        }
    }
    public static void main(String[] args){
        try {
            checkAge(23);
        } catch (InvalidAgeException e) {
            throw new RuntimeException(e);
        }
    }
}
