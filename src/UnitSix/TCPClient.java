package UnitSix;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        try{
            //1. create socket
            Socket socket = new Socket("localhost", 5050);
            System.out.println("Connected to the server");

            //2. create input and output stream
            PrintWriter out =
                    new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));

            //3. send message to server
            out.println("Hello Server, This is message form Client!");

            //4. recive response form server
            String message = in.readLine();
            System.out.println(message);

            //5. close socket
            socket.close();
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
