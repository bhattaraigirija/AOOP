package UnitFour;

import java.io.*;

public class BufferedByteStreamExample {
    public static void main(String[] args) {
        //writing to file using buffered class
        try(BufferedOutputStream bos =
                    new BufferedOutputStream(
                            new FileOutputStream(
                                    "buffered_example.txt"))
        ) {
            String str = "This is a test string from buffered class";
            byte[] bytes = str.getBytes();
            bos.write(bytes);

        }catch (IOException e){
            e.printStackTrace();
        }

        //reading form file using buffered class
        try(BufferedInputStream bis =
                    new BufferedInputStream(
                            new FileInputStream(
                                    "buffered_example.txt"))
        ){
            int i;
            while ((i = bis.read()) != -1) {
                System.out.print((char)i);
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
