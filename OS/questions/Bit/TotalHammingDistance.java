package Bit;

/**
 * Calculates the total Hamming distance between all pairs of integers in the array.
 * The Hamming distance between two integers is the number of bit positions in which they differ.
 * @param nums an array of non-negative integers
 * @return the total Hamming distance between all unique pairs in the array
 */
public class TotalHammingDistance {

    public static int totalHammingDistance(int[] nums) {
        int Total = 0;
        int n = nums.length;

        for(int bit=0;bit<32;bit++){
           int countOnes = 0;
           for(int num : nums){
              if((num & (1 << bit)) !=0 ){
                 countOnes++;
              }
           }

        int countZeroes = n-countOnes;
        Total+=countOnes * countZeroes;
        }

        return Total;
    }

    public static void main(String[] args) {
        System.out.println("Expected 8: " + totalHammingDistance(new int[]{4, 14, 4, 14}));
        System.out.println("Expected 4: " + totalHammingDistance(new int[]{1, 2, 3}));
        System.out.println("Expected 0: " + totalHammingDistance(new int[]{0, 0, 0}));
    }
}

