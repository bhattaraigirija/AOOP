package UnitOne;

import java.util.Arrays;
import java.util.Collections;

public class ArrayExample {
    public static void main(String[] args) {
        Integer[] arr ={100,2,33,94,5};
        String[] str ={"a","b","c","d"};
        double[] d ={1.5,2.3,3.7,4.0,5.5};


        Arrays.sort(arr);
        Arrays.sort(arr, Collections.reverseOrder());

        //method 2 - foreach loop
        for(int num:arr){
            System.out.println(num);
        }
    }
}
