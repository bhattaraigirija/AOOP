package UnitOne;
class addition{
    int add(int a, int b){
        return a+b;
    }

    double add(double a, double b){
        return a+b;
    }

    int add(int a, int b, int c){
        return a+b+c;
    }
}
public class OverloadingExample {
    public static void main(String[] args) {
        addition a= new addition();
        System.out.println("Sum is: "+a.add(1,2));
        System.out.println("Sum is: "+a.add(5.6,2.4));
        System.out.println("Sum is: "+a.add(5,6,2));


    }
}
