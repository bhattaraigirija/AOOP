package UnitSix;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.Socket;

public class UDPClient {
    public static void main(String[] args) {
        try{
            //1. setup socket and message
            DatagramSocket socket = new DatagramSocket();
            String msg = "Hello World!";
            byte[] buf = msg.getBytes();

            InetAddress address = InetAddress.getByName("localhost");
            int serverPort = 7000;

            //2. send message to server
            DatagramPacket packet = new DatagramPacket(
                    buf, buf.length, address, serverPort);
            socket.send(packet);
            System.out.println("Message sent to Server: " + msg);

            //3. get response from server
            byte[] buffer = new byte[1024];
            DatagramPacket receivePacket =
                    new DatagramPacket(buffer, buffer.length);
            socket.receive(receivePacket);

            String cMessage = new String(
                    receivePacket.getData(), 0, packet.getLength());
            System.out.println(cMessage);

            socket.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
