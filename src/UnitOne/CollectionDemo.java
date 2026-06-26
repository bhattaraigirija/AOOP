package UnitOne;

import java.util.ArrayList;
import java.util.List;

public class CollectionDemo {
    public static void main(String[] args) {
        //List Interface - Array List
        List<String> list=new ArrayList<>();
        list.add("apple");
        list.add("orange");
        list.add("banana");

        System.out.println(list);
        System.out.println(list.size());
        System.out.println(list.isEmpty());
        System.out.println(list.contains("apple"));
    }
}
