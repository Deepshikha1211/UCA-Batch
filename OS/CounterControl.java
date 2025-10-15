import java.util.Scanner;

public class CounterControl {
    private static final Object lock = new Object(); // Lock for thread control
    private static boolean running = false; // Flag to control counting
    private static boolean exit = false;    // Flag to exit the program

    public static void main(String[] args) {
        Thread counterThread = new Thread(() -> {
            int count = 0;
            while (true) {
                synchronized (lock) {
                    while (!running && !exit) { // Wait if not running
                        try {
                            lock.wait(); // Pauses the thread until notified
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (exit) break; // Exit condition
                }

                // Counting logic
                System.out.println("Count: " + count++);
                try {
                    Thread.sleep(1000); // Wait 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        counterThread.start(); // Start the counting thread

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter command (start/stop/exit): ");
            String command = sc.nextLine().trim().toLowerCase();

            synchronized (lock) {
                if (command.equals("start")) {
                    running = true;
                    lock.notify(); // Resume counting
                } else if (command.equals("stop")) {
                    running = false; // Pause counting
                } else if (command.equals("exit")) {
                    running = false;
                    exit = true;
                    lock.notify(); // Wake thread to exit
                    break;
                } else {
                    System.out.println("Invalid command!");
                }
            }
        }

        System.out.println("Program exited.");
        sc.close();
    }
}
