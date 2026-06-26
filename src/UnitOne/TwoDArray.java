package UnitOne;

public class TwoDArray {
    public static void main(String[] args) {
        //1D array
        int[] arr = {23,23,23,12,43,};

        //2d array
        int[][] arr2d ={
                {2,43,54,2,32},
                {32,43,23,12,34},
                {23,43,12,96,12}
        };
//        System.out.println(arr2d[2][3]);
        for(int[] data:arr2d){
            for(int i:data){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
