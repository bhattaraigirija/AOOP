package UnitSix;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) {
        try{
            //Step 1: create server socket bind the port on it
            ServerSocket ss = new ServerSocket(5050);
            System.out.println("Server started, waiting for client.....");

            //Step 2: accept the client connection
            Socket client = ss.accept();
            System.out.println("Client connected "+client.getInetAddress());

            //Step 3: create input and output stream
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(
                    client.getOutputStream(), true);


            //Step 4: process client message
            String clientMessage = in.readLine();
            System.out.println(clientMessage);

            //Step 5: send response to client
            out.println("Hello Client, This is message form server!");

            //Step 6: close connection
            ss.close();
            client.close();
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
