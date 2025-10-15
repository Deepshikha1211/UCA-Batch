package questions;
import java.util.*;

public class SudokuSolver2 {

    // Check if we can place character c at board[row][col]
    private boolean fill(char[][] board, int row, int col, char c) {
        // Check row and column for duplicates
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == c || board[i][col] == c) {
                return false;
            }
        }

        // Check the 3x3 box for duplicates
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startCol + j] == c) {
                    return false;
                }
            }
        }

        // If no duplicates found, it is safe to place c
        return true;
    }

    // Recursive backtracking solver
    private boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {           // iterate over rows
            for (int j = 0; j < 9; j++) {       // iterate over columns
                if (board[i][j] == '.') {      // if cell is empty
                    for (char c = '1'; c <= '9'; c++) { // try digits 1-9
                        if (fill(board, i, j, c)) {     // check if digit can be placed
                            board[i][j] = c;           // place digit
                            if (solve(board)) {         // recurse to solve the rest
                                return true;           // if solved, propagate true
                            } else {
                                board[i][j] = '.';      // backtrack if needed
                            }
                        }
                    }
                    return false; // no valid digit found for this cell
                }
            }
        }
        return true; // all cells are filled successfully
    }

    // Public method to solve the Sudoku
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    // Main method to test the Sudoku solver
    public static void main(String[] args) {
        SudokuSolver2 solver = new SudokuSolver2();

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
