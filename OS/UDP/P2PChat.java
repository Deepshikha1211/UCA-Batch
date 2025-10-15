package UDP;
import java.io.*;
import java.net.*;
import java.util.*;

public class P2PChat {
    private DatagramSocket socket;
    private InetAddress peerAddress;
    private int peerPort;

    public P2PChat(int myPort, String peerHost, int peerPort) throws Exception {
        socket = new DatagramSocket(myPort);
        this.peerAddress = InetAddress.getByName(peerHost);
        this.peerPort = peerPort;

        // Thread to listen for incoming messages
        new Thread(this::listen).start();

        // Read from keyboard and send messages
        Scanner sc = new Scanner(System.in);
        while (true) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) continue;
            sendMessage(line);
        }
    }

    private void listen() {
        byte[] buf = new byte[1024];
        while (true) {
            try {
                DatagramPacket packet = new DatagramPacket(buf, buf.length);
                socket.receive(packet);
                String msg = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Peer: " + msg);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void sendMessage(String msg) {
        try {
            byte[] buf = msg.getBytes();
            DatagramPacket packet = new DatagramPacket(buf, buf.length, peerAddress, peerPort);
            socket.send(packet);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Run: java P2PChat <myPort> <peerHost> <peerPort>
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.out.println("Usage: java P2PChat <myPort> <peerHost> <peerPort>");
            return;
        }
        int myPort = Integer.parseInt(args[0]);
        String peerHost = args[1];
        int peerPort = Integer.parseInt(args[2]);

        new P2PChat(myPort, peerHost, peerPort);
    }
}
