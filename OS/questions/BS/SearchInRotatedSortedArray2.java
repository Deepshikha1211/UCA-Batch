package BS;
public class SearchInRotatedSortedArray2 {
  /**
   * Given a sorted array that is rotated at some pivot and may contain duplicates, find the index of a target value. If the target is not found, return -1.
   *
   * Example: [2, 5, 6, 0, 0, 1, 2], target = 0 -> returns 3 or 4.
   *
   * @param nums - Rotated sorted integer array (may contain duplicates).
   * @param target - The integer to search for.
   * @returns int - Index of target or -1 if not found.
   */
  public int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check if mid is target
            if (arr[mid] == target) return mid;

            
            if (arr[low] == arr[mid] && arr[mid] == arr[high]) {
                low++;
                high--;
                continue;
            }

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    // Target is in left half
                    high = mid - 1;
                } else {
                    // Target is in right half
                    low = mid + 1;
                }
            } else {
                // Right half is sorted
                if (target > arr[mid] && target <= arr[high]) {
                    // Target is in right half
                    low = mid + 1;
                } else {
                    // Target is in left half
                    high = mid - 1;
                }
            }
        }

        // Target not found
    return -1;
  }

  /**
   * Main method for testing the SearchInRotatedSortedArrayWithDuplicates class.
   */
  public static void main(String[] args) {
    SearchInRotatedSortedArray2 s = new SearchInRotatedSortedArray2();
    int[] arr1 = {2, 5, 6, 0, 0, 1, 2};
    assert (s.search(arr1, 0) == 3 || s.search(arr1, 0) == 4) : "Test case 1 failed";
    int[] arr2 = {2, 2, 2, 3, 4, 2};
    assert s.search(arr2, 3) == 3 : "Test case 2 failed";
    assert s.search(arr2, 5) == -1 : "Test case 3 failed";
    System.out.println("All passed");
  }
}

