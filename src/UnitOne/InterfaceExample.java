package UnitOne;
interface fly{
    void flyable();
}

interface swim{
    void swimable();
}
class Duckk implements fly,swim{
    @Override
    public void flyable() {
        System.out.println("Duck flies");
    }
    @Override
    public void swimable() {
        System.out.println("Duck swims");
    }
}
public class InterfaceExample {
    public static void main(String[] args) {
        //Interface + Multiple Inheritance
        Duckk duck=new Duckk();
        duck.flyable();
        duck.swimable();
    }
}
