package UnitFour;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamExample {
    public static void main(String[] args) {

        //writing to a file using file-output-stream
        try (FileOutputStream fos =
                     new FileOutputStream("bca6th.txt")){
            String content = "This is a test content";
            byte[] bytes = content.getBytes();
            fos.write(bytes);
        }catch (IOException e){
            e.printStackTrace();
        }

        //reading for file using file-input-stream
        try(FileInputStream fis = new FileInputStream("bca6th.txt")){
            int i;
            while ((i = fis.read()) != -1) {
                System.out.print((char)i);
            }
        }catch (IOException e){

        }
    }
}
