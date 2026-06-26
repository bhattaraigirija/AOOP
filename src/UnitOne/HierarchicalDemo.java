package UnitOne;

class Circle{
    void displayData(){
        System.out.println("This is a Circle");
    }
}
class Rectangle extends Circle{
    void displayRectangle(){
        System.out.println("This is a Rectangle");
    }
}
class Square extends Circle{
    void displaySquare(){
        System.out.println("This is a Square");
    }
}
public class HierarchicalDemo {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.displayRectangle();
        r1.displayData();

        Square s1 = new Square();
        s1.displaySquare();
        s1.displayData();
    }
}
