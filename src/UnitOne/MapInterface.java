package UnitOne;

import java.util.HashMap;
import java.util.Map;

public class MapInterface {
    public static void main(String[] args) {
        Map<Integer,String> map=new HashMap<>();
        map.put(1,"apple");
        map.put(2,"orange");
        map.put(3,"banana");
        map.put(4,"apple");

        System.out.println(map);
        System.out.println(map.get(1));

    }
}
