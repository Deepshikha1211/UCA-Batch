package TCP;

import java.net.*;
import java.util.HashSet;
import java.util.Set;

/**
 * A simple UDP Echo Server
 * - Tracks active clients
 * - Removes client from active list when it sends "exit"
 */
public class UdpEchoServer {
    public static void main(String[] args) {
        int port = 12345;               // Server will listen on this port
        byte[] buffer = new byte[1024]; // Buffer to store incoming data

        Set<String> clients = new HashSet<>(); // Active clients

        try (DatagramSocket socket = new DatagramSocket(port)) {
            System.out.println("✅ UDP Echo Server started on port " + port);

            while (true) {
                // ---------------- RECEIVE ----------------
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String msg = new String(packet.getData(), 0, packet.getLength());

                // Identify client
                InetAddress clientAddr = packet.getAddress();
                int clientPort = packet.getPort();
                String clientKey = clientAddr.toString() + ":" + clientPort;

                if (msg.equalsIgnoreCase("exit")) {
                    // Remove client from active list
                    clients.remove(clientKey);
                    System.out.println("👋 Client " + clientKey + " exited.");
                    System.out.println("👥 Active clients: " + clients);
                    continue; // don't echo "exit"
                }

                // Add client to active list
                clients.add(clientKey);

                System.out.println("📩 Received from " + clientKey + " -> " + msg);
                System.out.println("👥 Active clients: " + clients);

                // ---------------- SEND ----------------
                String response = "Echo back : " + msg;
                byte[] sendData = response.getBytes();

                DatagramPacket sendPacket = new DatagramPacket(
                        sendData, sendData.length,
                        clientAddr, clientPort
                );

                socket.send(sendPacket);
                System.out.println("📤 Sent to " + clientKey + " -> " + response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
