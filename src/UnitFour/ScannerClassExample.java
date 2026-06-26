package UnitFour;

import java.util.Scanner;

public class ScannerClassExample {
    public static void main(String[] args) {

        //create scanner class object to get input form keyboard
        Scanner sc = new Scanner(System.in);

        //read single word
        System.out.println("Enter First Name:");
        String firstName = sc.next();

        System.out.println("Enter Last Name:");
        String lastName = sc.next();

        System.out.println("Enter Age of Student:");
        int age = sc.nextInt();

        System.out.println("Address:");
        String address = sc.nextLine();

        System.out.println("Enter Height: ");
        double height = sc.nextDouble();

        System.out.println("First Name: "+firstName);
        System.out.println("Last Name: "+lastName);
        System.out.println("Age: "+age);
        System.out.println("Address: "+address);
        System.out.println("Height: "+height);

        sc.close();



    }
}
