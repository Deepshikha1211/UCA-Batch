package SortingAlgos;
public class InsertionSort {

    // Method to perform insertion sort
    public void insertionsort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i]; // Element to be inserted into the sorted part
            int j = i - 1;

            // Shift elements greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }

            // Place the key at its correct position
            arr[j + 1] = key;
        }
    }

    // Main method to test insertion sort
    public static void main(String[] args) {
        InsertionSort is = new InsertionSort();

        int[] arr = {64, 25, 12, 22, 11}; // Example array

        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        is.insertionsort(arr); // Sort the array

        System.out.println("\nSorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
