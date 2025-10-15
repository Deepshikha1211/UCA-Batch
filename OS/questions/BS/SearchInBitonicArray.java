package BS;
public class SearchInBitonicArray {
  /**
   * A bitonic array is first strictly increasing then strictly decreasing. 
   * Given such a bitonic array and a target value, return the index of the target if it exists, otherwise return -1.
   *
   * Example: [1, 3, 8, 12, 4, 2], target = 4 -> returns 4.
   *
   * @param nums - Bitonic array of integers (length >= 3).
   * @param target - The integer to search for.
   * @returns int - Index of target or -1 if not found.
   */
  public int searchBitonic(int[] nums, int target) {
    int peak = findPivot(nums);

    int left = BS(0,peak,nums,target,true); //increasing part
    if(left!=-1) return left;

    return BS(peak+1,nums.length-1,nums,target,false); //decreasing part
  }

  public int findPivot(int[] nums){
    int low = 0;
    int high = nums.length-1;
    
    while(low<high) {
      int mid = low+(high-low)/2;
      if(nums[mid]<nums[mid+1]){
        //we are in increasing part
        low = mid+1;
      }else{
        high = mid;
      }

    }

    return low;

  }

  public int BS(int low, int high, int[]nums, int target, boolean asc){
    while(low<=high){
      int mid = low+(high-low)/2;
      if(nums[mid]==target) {
        return mid;
      }else{
        if(asc){
          if(nums[mid]>target){
            high = mid-1;
          }else{
            low = mid+1;
          }
        }else{
          if(nums[mid]>target){
            low = mid+1;
          }else{
            high = mid-1;
          } 
        }
      }
      
    }

    return -1;
  }

  /**
   * Main method for testing the SearchInBitonicArray class.
   */
  public static void main(String[] args) {
    SearchInBitonicArray s = new SearchInBitonicArray();
    int[] arr = {1, 3, 8, 12, 4, 2};
    assert s.searchBitonic(arr, 4) == 4 : "Test case 1 failed";
    assert s.searchBitonic(arr, 12) == 3 : "Test case 2 failed";
    assert s.searchBitonic(arr, 5) == -1 : "Test case 3 failed";
    assert s.searchBitonic(arr, 1) == 0 : "Test case 4 failed";
  }
}

