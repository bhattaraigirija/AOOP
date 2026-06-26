package UnitOne;

public class Looping {
    public static void main(String[] args) {
        //control statement - for loop
        for(int a = 0; a <= 5; a++){
            System.out.println("From For Loop "+ a);
        }

        //control statement - while loop
        int i = 0;
        while(i<=5){
            System.out.println("From While Loop "+ i);
            i++;
        }

        //control Statement - do while loop
        int j = 0;
        do{
           System.out.println("From Do While Loop "+ j);
           j++;
        }while(j<=5);
    }
}
