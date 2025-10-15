package questions;
import java.util.*;

public class SudokuSolver {

    // Recursive backtracking function to solve Sudoku
    private boolean solve(char[][] board, List<int[]> unknown, int cursor,
                          Set<Character>[] row, Set<Character>[] col, Set<Character>[] box) {
        // Base case: if all empty cells are filled, solution is found
        if (cursor == unknown.size()) return true;

        // Get current empty cell
        int[] curr = unknown.get(cursor);
        int i = curr[0], j = curr[1];
        int boxIndex = (i / 3) * 3 + (j / 3); // find which 3x3 box this cell belongs to

        // Try placing digits 1 to 9
        for (char c = '1'; c <= '9'; c++) {
            // Skip if digit already exists in the row, column, or box
            if (row[i].contains(c) || col[j].contains(c) || box[boxIndex].contains(c)) continue;

            // Place digit
            board[i][j] = c;
            row[i].add(c);
            col[j].add(c);
            box[boxIndex].add(c);

            // Recursively solve the rest
            if (solve(board, unknown, cursor + 1, row, col, box)) return true;

            // Backtrack: undo placement
            board[i][j] = '.';
            row[i].remove(c);
            col[j].remove(c);
            box[boxIndex].remove(c);
        }

        // No valid digit found, backtrack
        return false;
    }

    
    public void solveSudoku(char[][] board) {
        Set<Character>[] row = new HashSet[9];
        Set<Character>[] col = new HashSet[9];
        Set<Character>[] box = new HashSet[9];
        List<int[]> unknown = new ArrayList<>();

        // Initialize sets for rows, columns, and boxes
        for (int i = 0; i < 9; i++) {
            row[i] = new HashSet<>();
            col[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }

        // Fill sets with existing numbers and record unknown cells
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    unknown.add(new int[]{i, j}); // store empty cell position
                } else {
                    char c = board[i][j];
                    row[i].add(c);
                    col[j].add(c);
                    int boxIndex = (i / 3) * 3 + (j / 3);
                    box[boxIndex].add(c);
                }
            }
        }

       
        solve(board, unknown, 0, row, col, box);
    }

    
    public static void main(String[] args) {
        SudokuSolver solver = new SudokuSolver();

        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };

        System.out.println("Original Sudoku:");
        printBoard(board);

        solver.solveSudoku(board);

        System.out.println("\nSolved Sudoku:");
        printBoard(board);
    }

    // Helper function to print the Sudoku board
    private static void printBoard(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
