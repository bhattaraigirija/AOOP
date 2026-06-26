package UnitOne;

class Cat{
    void meow(){
        System.out.println("Meowwwww");
    }
}
class Dog extends Cat{
    void woof(){
        System.out.println("Woof");
    }
}
public class InheritanceExample extends Dog {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.meow();
        d.woof();
    }
}
