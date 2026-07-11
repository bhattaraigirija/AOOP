package UnitSix;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {
    public static void main(String[] args) {
        try{
            //1. create datagram socket
            DatagramSocket socket = new DatagramSocket(7000);
            System.out.println("UDP server is running....");

            //define bugger size
            byte[] buf = new byte[1024];

            //2. accept client request
            DatagramPacket packet = new DatagramPacket(buf, buf.length);
            socket.receive(packet);

            //3. client message
            String cMessage = new String(packet.getData(), 0, packet.getLength());
            System.out.println(cMessage);


            //4. response for client
            String message = "Hello Client, Data Received!!!";
            byte[] messageBytes = message.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                    messageBytes, messageBytes.length, packet.getSocketAddress());
            socket.send(sendPacket);

            socket.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
