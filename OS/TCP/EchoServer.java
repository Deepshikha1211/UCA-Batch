package TCP;

import java.io.*;   // For I/O classes (BufferedReader, PrintWriter, etc.)
import java.net.*;  // For networking classes (ServerSocket, Socket)

/**
 * A Multi-threaded Echo Server
 * - Listens for clients on a given port
 * - Spawns a new thread for each client
 * - Echoes back whatever the client sends
 */
public class EchoServer {

    public static void main(String args[]) {
        int port = 12345;       // Port number where server will listen
        ServerSocket server = null;   // ServerSocket to accept client connections

        // Try to create a ServerSocket
        try {
            server = new ServerSocket(port);   // Bind server to given port
            System.out.println("Server started successfully on port " + port);
        } catch (Exception e) {
            System.out.println("Failed to start server on port " + port);
            e.printStackTrace();
            return;  // Exit if server cannot be started
        }

        // Server runs continuously to accept multiple clients
        while (true) {
            try {
                // Wait for a client to connect
                Socket client = server.accept();  // Blocking call
                System.out.println("Client connected from: " + client.getRemoteSocketAddress());

                // Create a new thread to handle this client
                Thread t = new Thread(() -> handleClient(client));
                t.start(); // Start the thread
            } catch (Exception e) {
                System.out.println("Error while accepting a client connection.");
                e.printStackTrace();
            }
        }
    }

    /**
     * Handles communication with a single client
     * Runs in a separate thread for each client
     */
    public static void handleClient(Socket client) {
        // Try-with-resources: automatically closes streams when done
        try (
            // Input stream: read data sent by client
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));

            // Output stream: send data back to client
            PrintWriter out = new PrintWriter(client.getOutputStream(), true); // true = auto-flush
        ) {
            String line;
            // Keep reading messages until client disconnects
            while ((line = in.readLine()) != null) {
                System.out.println("Received from Client: " + line);  // Print on server console
                out.println("Echo back : " + line);                   // Send back response
            }

        } catch (Exception e) {
            System.out.println("Error while handling client.");
            e.printStackTrace();
        } finally {
            // Ensure client socket is always closed
            closeConnection(client);
        }
    }

    /**
     * Utility method to safely close the client connection
     */
    public static void closeConnection(Socket client) {
        try {
            client.close();
            System.out.println("Closed connection with client.");
        } catch (Exception e) {
            // Ignore errors while closing
        }
    }
}


