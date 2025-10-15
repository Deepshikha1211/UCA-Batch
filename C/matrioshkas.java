import java.util.Stack;

/**
 * Problem Statement:
 *
 * In Russian culture, a Matrioshka is a nesting doll where each doll can contain smaller dolls.
 * In the generalized version, each toy is represented by an integer k.
 * - A toy starts with -k and ends with k.
 * - A toy can contain other toys, but the sum of the sizes of the directly contained toys
 *   must be strictly less than the size of the outer toy.
 *
 * You are given a sequence of integers. Determine whether it represents a valid nesting of
 * generalized matrioshka toys.
 *
 * Return true if the sequence is valid, otherwise return false.
 *
 * Example:
 * Input: [-9, -7, -2, 2, -3, -2, -1, 1, 2, 3, 7, 9]
 * Output: :-) Matrioshka!
 *
 * Constraints:
 * - The sequence is well-formed (no missing numbers, only integers).
 * - No two toys of the same size can overlap.
 */

public class matrioshkas {

    // Helper class to store a toy's size and the sum of directly contained toys
    class Toy {
        int size;
        int sumInside;

        public Toy(int size) {
            this.size = size;
            this.sumInside = 0;
        }
    }

    // Function to validate the sequence
    public boolean isValidMatrioshka(int[] arr) {
        Stack<Toy> stack = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                // Start of a new toy: push it onto the stack with its size
                stack.push(new Toy(-arr[i]));
            } else {
                // End of a toy: validate matching and containment rules
                if (stack.isEmpty()) return false;

                Toy top = stack.pop();

                // The closing value must match the toy size
                if (top.size != arr[i]) return false;

                // The sum of directly nested toys must be strictly less than this toy's size
                if (top.sumInside >= top.size) return false;

                // Add this toy's size to the parent's sum (if it exists)
                if (!stack.isEmpty()) {
                    stack.peek().sumInside += top.size;
                }
            }
        }

        // If stack is empty, all toys were properly closed
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        matrioshkas obj = new matrioshkas(); // create an instance

        int[] arr = {-9, -7, -2, 2, -3, -2, -1, 1, 2, 3, 7, 9};
        System.out.println(obj.isValidMatrioshka(arr) ? ":-) Matrioshka!" : ":-(");
    }
}
