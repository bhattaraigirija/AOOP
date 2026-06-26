package UnitOne;

public class ReturnExample {
    static int add(int a,int b){
       return a+b;
    }

    public static void main(String[] args) {
        int res = add(3,5);
        System.out.println("Result: "+res);
    }
}
