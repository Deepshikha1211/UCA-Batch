package BS;
public class SearchInsertPosition {
  /**
   * Given a sorted array of distinct integers and a target value, return the index if the target is found. 
   * If not, return the index where it would be if inserted in order.
   *
   * Example: [1, 3, 5, 6], target = 5 -> returns 2; target = 2 -> returns 1.
   *
   * @param nums - Sorted integer array (distinct values).
   * @param target - The integer to search for or insert.
   * @returns int - Index of target or insertion position.
   */
  public int searchInsert(int[] nums, int target) {
   int low = 0, high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid; // target found
            } else if (nums[mid] < target) {
                low = mid + 1; // search right half
            } else {
                high = mid - 1; // search left half
            }
        }

        // If not found
        return low;
   }

  /**
   * Main method for testing the SearchInsertPosition class.
   */
  public static void main(String[] args) {
    SearchInsertPosition s = new SearchInsertPosition();
    int[] arr = {1, 3, 5, 6};
    assert s.searchInsert(arr, 5) == 2 : "Test case 1 failed";
    assert s.searchInsert(arr, 2) == 1 : "Test case 2 failed";
    assert s.searchInsert(arr, 7) == 4 : "Test case 3 failed";
    assert s.searchInsert(arr, 0) == 0 : "Test case 4 failed";
    System.out.println("All test cases passed!");
  }
}
