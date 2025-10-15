/*import java.util.*;

public class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        // Create a max heap using reverseOrder comparator
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

        // Add all elements to the heap
        for (int i : nums) {
            q.add(i);
        }

        // Poll k times to get the kth largest
        int ans = 0;
        for (int i = 0; i < k; i++) {
            ans = q.poll();
        }

        return ans;
    }

    public static void main(String[] args) {
        KthLargestElement obj = new KthLargestElement();
        
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        
        System.out.println("The " + k + "th largest element is: " + obj.findKthLargest(nums, k));

        int[] nums2 = {7, 10, 4, 3, 20, 15};
        k = 3;
        System.out.println("The " + k + "th largest element is: " + obj.findKthLargest(nums2, k));
    }
}
*/


import java.util.PriorityQueue;

public class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        // Min heap to store k largest elements
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();  // Remove smallest element to keep size = k
            }
        }

        // The root of the min heap is the kth largest element
        return minHeap.peek();
    }

    public static void main(String[] args) {
        KthLargestElement obj = new KthLargestElement();

        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println("The " + k + "th largest element is: " + obj.findKthLargest(nums, k));

        int[] nums2 = {7, 10, 4, 3, 20, 15};
        k = 3;
        System.out.println("The " + k + "th largest element is: " + obj.findKthLargest(nums2, k));
    }
}
