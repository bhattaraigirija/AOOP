package UnitFour;

import java.io.File;
import java.io.IOException;

public class FileExample {
    public static void main(String[] args) {
        File file = new File("FileExample.txt");

        //file creation
        try{
            if(file.createNewFile()){
                System.out.println("File created");
            }else {
                System.out.println("File already exists");
            }
        }catch(IOException e){
            e.printStackTrace();
        }

        //get file properties
        System.out.println("File Path: " + file.getAbsolutePath());
        System.out.println("File Name: " + file.getName());

        if(file.delete()){
            System.out.println("File deleted "+ file.getName());
        }else{
            System.out.println("Something went wrong.");
        }


    }
}
