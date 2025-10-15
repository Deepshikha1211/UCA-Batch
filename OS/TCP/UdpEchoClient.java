package TCP;

import java.net.*;
import java.util.Scanner;

/**
 * A simple UDP Echo Client
 * - Sends user input to the server
 * - Receives echoed messages back from server
 * - Notifies server when exiting
 */
public class UdpEchoClient {
    public static void main(String[] args) {
        String serverHost = "localhost"; // Server address
        int serverPort = 12345;          // Server port

        try (
            DatagramSocket socket = new DatagramSocket(); // UDP socket
            Scanner sc = new Scanner(System.in)           // User input
        ) {
            System.out.println("✅ UDP Client started. Type 'exit' to quit.");

            while (true) {
                // ---------------- USER INPUT ----------------
                System.out.print("Enter message: ");
                String msg = sc.nextLine();

                // Convert string to bytes
                byte[] sendData = msg.getBytes();
                InetAddress serverAddr = InetAddress.getByName(serverHost);

                // Create datagram packet
                DatagramPacket sendPacket = new DatagramPacket(
                        sendData, sendData.length, serverAddr, serverPort
                );

                // Send packet to server
                socket.send(sendPacket);

                // Exit condition
                if (msg.equalsIgnoreCase("exit")) {
                    System.out.println("👋 Client exiting...");
                    break; // do not wait for reply
                }

                // ---------------- RECEIVE ----------------
                byte[] buffer = new byte[1024];
                DatagramPacket recvPacket = new DatagramPacket(buffer, buffer.length);

                // Wait for server's reply (blocking)
                socket.receive(recvPacket);

                // Extract reply string
                String reply = new String(recvPacket.getData(), 0, recvPacket.getLength());
                System.out.println("💬 Server replied: " + reply);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
