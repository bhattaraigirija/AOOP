package UnitOne;

import java.util.Vector;

public class TwoDVector {
    public static void main(String[] args) {
        Vector<Vector<Integer>> matrix = new Vector<>();
        Vector<Integer> data1 = new Vector<>();
        Vector<Integer> data2 = new Vector<>();

        //add data on data1
        data1.add(1);
        data1.add(2);
        data1.add(3);

        //add data on data2
        data2.add(5);
        data2.add(6);
        data2.add(7);

        matrix.add(data1);
        matrix.add(data2);

        for (Vector<Integer> row : matrix) {
            for (Integer col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
