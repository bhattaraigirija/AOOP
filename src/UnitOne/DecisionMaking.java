package UnitOne;

public class DecisionMaking {
    public static void main(String[] args){
        //multiple else if
       int m = 80;
       if(m>=90 ){
           System.out.println("First Division");
       }else if(m>=80){
           System.out.println("Second Division");
       }else if(m>=70){
           System.out.println("Third Division");
       }else{
           System.out.println("Fail");
       }

       //nested if
        int age = 19;
        String citizen ="Indian";
        if(age>=18){
            if(citizen.equals("Nepali")){
                System.out.println("Can Vote");
            }else {
                System.out.println("Citizen must be Nepali  ");
            }
        }else {
            System.out.println("Age must be greater then 18");
        }
    }
}

