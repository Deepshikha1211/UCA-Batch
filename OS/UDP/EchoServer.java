package UDP;
import java.net.*;

class EchoServer {
    public static void main(String args[]) throws Exception {
        DatagramSocket d = new DatagramSocket(9090);
        System.out.println("UDP Server started... waiting for messages.");
        while (true) {
            byte[] received = new byte[1024];
            DatagramPacket dp = new DatagramPacket(received, received.length);
            d.receive(dp);
            String message = new String(dp.getData(), 0, dp.getLength()).trim();
            InetAddress ipAddress = dp.getAddress();
            System.out.println(ipAddress + " : " + message);
            if (message.equalsIgnoreCase("exit")) {
                System.out.println("Server shutting down...");
                break;
            }
        }
        
    }
}
