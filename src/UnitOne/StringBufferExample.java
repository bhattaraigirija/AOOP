package UnitOne;

public class StringBufferExample {
    public static void main(String[] args) {

        //1. string class and its operation
        String firstname = "Ram";
        System.out.println(firstname.length());

        //2. StringBuffer class and its operation
        StringBuffer sb = new StringBuffer("This is my data");
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.append(" Limbu"));

    }
}
