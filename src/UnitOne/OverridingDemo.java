package UnitOne;
class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Duck extends Animal{
    @Override
    void sound(){
        System.out.println("Duck makes sound");
    }
}

public class OverridingDemo {
    public static void main(String[] args) {
        Duck d = new Duck();
        d.sound();
    }
}
