package Bit;

public class XorOfAllSubsets {

    public static int xorOfAllSubsets(int[] nums) {
        if (nums.length == 1) return nums[0];
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Expected 5: " + xorOfAllSubsets(new int[]{5}));
        System.out.println("Expected 0: " + xorOfAllSubsets(new int[]{1, 2}));
        System.out.println("Expected 0: " + xorOfAllSubsets(new int[]{1, 2, 3}));
    }
}
