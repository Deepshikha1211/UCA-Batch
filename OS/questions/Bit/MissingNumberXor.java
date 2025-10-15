package Bit;

/**
 * Finds the missing number in an array containing all distinct numbers from 0 to n inclusive with one missing.
 * Key constraints: The array size is n, containing numbers from 0 to n with exactly one missing.
 * @param nums an array containing distinct integers from 0 to n with exactly one missing
 * @return the missing integer in the range [0, n]
 */
public class MissingNumberXor {

    public static int findMissingNumber(int[] nums) {
        int n = nums.length;
        int xorFull = 0;
        int xorArray = 0;

        // XOR all numbers from 0 to n
        for (int i = 0; i <= n; i++) {
            xorFull ^= i;
        }

        // XOR all numbers in the array
        for (int num : nums) {
            xorArray ^= num;
        }

        // XOR of these two gives the missing number
        return xorFull ^ xorArray;
    }

    public static void main(String[] args) {
        System.out.println("Expected 2: " + findMissingNumber(new int[]{3, 0, 1}));
        System.out.println("Expected 3: " + findMissingNumber(new int[]{0, 1, 2, 4}));
        System.out.println("Expected 7: " + findMissingNumber(new int[]{1, 0, 4, 3, 2, 6, 5}));
    }
}

