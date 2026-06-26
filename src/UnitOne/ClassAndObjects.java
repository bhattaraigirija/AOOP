package UnitOne;

class Test{
    String abc = "abc";
    Integer data = 99;
    void displayString(){
        System.out.println("My String data is: "+abc);
    }
    void displayInteger(){
        System.out.println("My Int data is: "+data);
    }

}

public class ClassAndObjects {
    public static void main(String[] args) {
        Test t1 = new Test();
        t1.displayString();

        new Test().displayInteger();
    }
}
