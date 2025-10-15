package BS;
public class SearchInRotatedSortedArray {
  /**
   * Given a sorted array that is rotated at some pivot (with no duplicate values), find the index of a target value. If the target is not found, return -1.
   *
   * Example: [4, 5, 6, 7, 0, 1, 2], target = 0 -> returns 4.
   *
   * @param nums - Rotated sorted integer array (no duplicates).
   * @param target - The integer to search for.
   * @returns int - Index of target or -1 if not found.
   */
  public int search(int[] arr, int target) {
        int n = arr.length;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(arr[low]<=arr[mid]){
                //sorted in left half
              if(target>=arr[low] && target<arr[mid]){
                  //target lies in left half
                  high=mid-1;
              }else{
                  //target lies in right half
                  low=mid+1;
              }
            }else{
                //sorted in right half
                if(target>arr[mid] && target<=arr[high]){
                    //target lies in right half
                    low=mid+1;
                }else{
                    //target lies in left half
                    high=mid-1;
                }
            }
        }
         return -1;
  }

  /**
   * Main method for testing the SearchInRotatedSortedArray class.
   */
  public static void main(String[] args) {
    SearchInRotatedSortedArray s = new SearchInRotatedSortedArray();
    int[] arr1 = {4, 5, 6, 7, 0, 1, 2};
    assert s.search(arr1, 0) == 4 : "Test case 1 failed";
    assert s.search(arr1, 3) == -1 : "Test case 2 failed";
    int[] arr2 = {3, 1};
    assert s.search(arr2, 3) == 0 : "Test case 3 failed";
    System.out.println("All passed");
  }
}
