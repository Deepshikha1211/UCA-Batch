package questions;
import java.util.*;

public class ValidSudoku {

    // Function to check whether a given Sudoku board is valid
    public static boolean isValidSudoku(char[][] board) {

        // Check each row
        for (int i = 0; i < 9; i++) {
            Set<Character> row = new HashSet<>(); // to track numbers in the current row
            for (int j = 0; j < 9; j++) {
                // if cell is not empty ('.') and number already exists in row -> invalid
                if (board[i][j] != '.' && !row.add(board[i][j])) {
                    return false;
                }
            }
        }

        // Check each column
        for (int j = 0; j < 9; j++) {
            Set<Character> col = new HashSet<>(); // to track numbers in the current column
            for (int i = 0; i < 9; i++) {
                // if cell is not empty ('.') and number already exists in column -> invalid
                if (board[i][j] != '.' && !col.add(board[i][j])) {
                    return false;
                }
            }
        }

        // Check each 3x3 sub-box
        // We move in steps of 3 to cover all 9 sub-boxes
        for (int boxRow = 0; boxRow < 9; boxRow += 3) {
            for (int boxCol = 0; boxCol < 9; boxCol += 3) {

                Set<Character> box = new HashSet<>(); // track numbers inside current 3x3 box

                // iterate inside one 3x3 box
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        char val = board[boxRow + i][boxCol + j];
                        // if cell is not empty ('.') and number already exists in this box -> invalid
                        if (val != '.' && !box.add(val)) {
                            return false;
                        }
                    }
                }
            }
        }

        // If no conflicts found in row, col, or sub-box -> board is valid
        return true;
    }

    
    public static void main(String[] args) {
        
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

        
        if (isValidSudoku(board)) {
            System.out.println("The given Sudoku board is VALID");
        } else {
            System.out.println("The given Sudoku board is INVALID");
        }
    }
}
