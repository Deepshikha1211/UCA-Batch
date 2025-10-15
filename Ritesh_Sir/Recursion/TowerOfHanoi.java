package Recursion;

public class TowerOfHanoi {

    // Recursive function to solve Tower of Hanoi
    public static void solveHanoi(int n, char fromRod, char toRod, char auxRod) {
        // Base case: If there's only 1 disk, just move it directly
        if (n == 1) {
            System.out.println("Move disk 1 from rod " + fromRod + " to rod " + toRod);
            return;
        }

        // Step 1: Move (n-1) disks from source rod to auxiliary rod
        solveHanoi(n - 1, fromRod, auxRod, toRod);

        // Step 2: Move the nth (largest) disk from source rod to target rod
        System.out.println("Move disk " + n + " from rod " + fromRod + " to rod " + toRod);

        // Step 3: Move the (n-1) disks from auxiliary rod to target rod
        solveHanoi(n - 1, auxRod, toRod, fromRod);
    }

    public static void main(String[] args) {
        int n = 3; // Number of disks
        System.out.println("Tower of Hanoi solution for " + n + " disks:");
        solveHanoi(n, 'A', 'C', 'B'); // A = source, C = destination, B = auxiliary
    }
}
