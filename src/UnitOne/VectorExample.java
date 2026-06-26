package UnitOne;

import java.util.Vector;

public class VectorExample {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();
        vector.add(21);
        vector.add(42);
        vector.add(53);
        vector.add(41);

        //display vector data
        for(Integer data :vector){
            System.out.println(data);
        }

        //get single value
        System.out.println("Vectore Size "+vector.size());
        System.out.println("Second data "+vector.get(2));

        Vector<String> sdata = new Vector<>();
        sdata.add("Apple");
        sdata.add("Banana");
        sdata.add("Orange");
        sdata.add("Watermelon");
        sdata.add("Pineapple");

        for(String data :sdata){
            System.out.println(data);
        }

        System.out.println("Vector Size "+sdata.size());
        System.out.println("First data "+sdata.get(0));

    }
}
