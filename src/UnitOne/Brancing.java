package UnitOne;

public class Brancing {
    public static void main(String[] args) {
        //1. break
        for(int i=1;i<=7;i++){
            if(i==3){
                break;
            }
            System.out.println("Break Data: "+i);
        }

        //2. continue
        for(int i=1;i<=7;i++){
            if(i==3){
                continue;
            }
            System.out.println("Continue Data: "+i);
        }


    }
}
