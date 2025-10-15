package SortingAlgos;
public class SelectionSort {

    // Method to perform selection sort
    public void selectionsort(int[] arr) {
        int n = arr.length;

        // Move the boundary of the unsorted part one by one
        for (int i = 0; i < n - 1; i++) {
            // Assume the first element is the minimum
            int minIndex = i;

            // Find the actual minimum element in the unsorted part
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Update minIndex if smaller element is found
                }
            }

            // Swap the found minimum element with the first element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Main method to test selection sort
    public static void main(String[] args) {
        SelectionSort ss = new SelectionSort();

        int[] arr = {64, 25, 12, 22, 11}; // Hardcoded example array

        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        ss.selectionsort(arr); // Sort the array

        System.out.println("\nSorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

