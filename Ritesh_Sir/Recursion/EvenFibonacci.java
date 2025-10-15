package Recursion;

public class EvenFibonacci {

    public static int sum_even_fibs(int n) {
        int prev = 0;   // E(n-2)
        int curr = 2;   // E(n-1), first even Fibonacci number
        int sum = 0;

        while (curr < n) {
            sum += curr; // add current even Fibonacci
            int next = 4 * curr + prev; // recurrence relation
            prev = curr;
            curr = next;
        }
        return sum;
    }

    public static void main(String[] args) {
        int result = sum_even_fibs(100);
        System.out.println(result); // should print 44
    }
}
