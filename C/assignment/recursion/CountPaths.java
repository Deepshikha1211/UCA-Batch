package recursion;

public class CountPaths {
  /**
   * Count the number of unique paths from (x, y) to (0, 0) in an m x n grid.
   * Uses recursion.
/**
 * Given a grid of size m x n, you are initially positioned at (x, y) and
 * you want to reach (0, 0). You can only move either up, down, left or 
 * right at any point in time.
 * 
 * Determine the number of possible unique paths from (x, y) to (0, 0).
 * 
 * Constraints:
 * 1. You cannot move outside the grid.
 * 2. You do not want to take unnecessary steps, so you will only move 
 *    in directions that bring you closer to (0, 0).
 * 3. 0 <= x < m
 * 4. 0 <= y < n
 * 5. 1 <= m, n <= 100
   */
  public int countPaths(int m, int n, int x, int y) {
    // Base case: reached destination
    if (x == 0 && y == 0) return 1;

    // Out of bounds
    if (x < 0 || y < 0) return 0;

    // Recurse: move up and move left
    int up = countPaths(m, n, x - 1, y);
    int left = countPaths(m, n, x, y - 1);

    return up + left;
  }

  /**
   * Main method for testing the CountPaths class.
   */
  public static void main(String[] args) {
    CountPaths cp = new CountPaths();

    assert cp.countPaths(3, 3, 2, 2) == 6 : "Test case 1 failed";
    assert cp.countPaths(3, 3, 1, 1) == 2 : "Test case 2 failed";
    assert cp.countPaths(3, 3, 0, 0) == 1 : "Test case 3 failed";

    System.out.println("All test cases passed!");
  }
}

