package Sudoku;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Checks the board and make sure that the board itself is unique. 
 */
public class OfficialBoard {
    private static int board[][];
    private static Random rng; // seed comes from the seed generator :)
    private static int numSolutions;

    public static void main(String[] args) {
        Generator generator = new Generator();
        board = generator.getBoard();

        rng = new Random(generator.getSeed());

        removeTiles(0);

        boardCheck(board);
    }

    /**
     * Counts the total number of empty cells left on the board
     * @param copyBoard
     * @return
     */
    private static int numEmptyCells(int copyBoard[][]){
        int returnVal = 0;

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(copyBoard[i][j] == 0) returnVal++;
            }
        }

        return returnVal;
    }

    private static boolean isValid(int copyBoard[][], int row, int col, int value){
        // Horizontal and vertical Check
        for(int i = 0; i < 9; i++){
            if(copyBoard[i][col] == value) return false; // Horizontal Check
            else if(copyBoard[row][i] == value) return false; // Vertical Check
        }

        // Get the starting spot of the row and col for box check (3 / 3) = 0 * 3 = 0 (in the top row)
        int rowStart = (row / 3) * 3;
        int colStart = (col / 3) * 3;

        // Box Check
        for(int c = rowStart; c < rowStart + 3; c++){
            for(int r = colStart; r < colStart + 3; r++){
                if(copyBoard[c][r] == value) return false;
            }
        }

        copyBoard[row][col] = value;

        return true;
    }

    private static boolean validBoard(){
        numSolutions = 0;

        validRecursiveSolve(board);

        if(numSolutions != 1){
            return false;
        }
        return true;
    }

    private static void validRecursiveSolve(int copyBoard[][]){
        if(numSolutions >= 2) return;
        
        if(numEmptyCells(copyBoard) == 0){
            numSolutions++; 
            return;
        }

        // Grabs number 1-9
        int numbers[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        // next empty cell:
        int row = 0, col = 0;

        boolean found = false;
        for(int i = 0; i < 9 && !found; i++){
            for(int j = 0; j < 9; j++){
                if(copyBoard[i][j] == 0){
                    row = i;
                    col = j;
                    found = true;
                    break;
                }
            }
        }

        for(int i = 0; i < 9; i++){
            if(isValid(copyBoard, row, col, numbers[i])){
                copyBoard[row][col] = numbers[i];
                validRecursiveSolve(copyBoard);
                copyBoard[row][col] = 0;
            }
        }
    }

    private static void removeTiles(int numberToRemove){
        int tempNum;
        if(numberToRemove < 0 || numberToRemove > 81){
            System.out.println("FAILED");
            return;
        }
        int numLeft = numberToRemove;

        List<Integer> availableOptions = new ArrayList<>();
        for(int k = 0; k <= 80; k++){
            availableOptions.add(k);
        }
        Collections.shuffle(availableOptions, rng);

        while(numLeft > 0){
            for (int index : availableOptions) {
                int row = index / 9;
                int col = index % 9;

                tempNum = board[row][col];
                board[row][col] = 0;

                if (!validBoard()) {
                    board[row][col] = tempNum; // undo
                }
                else{
                    numLeft--;
                }
                if(numLeft == 0){
                    break;
                }
            }
        }
    }

    private static void boardCheck(int[][] board){
        System.out.println();

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(j == 2 || j == 5){
                    if(board[i][j] == 0){
                        System.out.print("X");
                    }
                    else{
                        System.out.print(board[i][j]);
                    }
                    System.out.print(" | ");
                }
                else{
                    if(board[i][j] == 0){
                        System.out.print("X");
                    }
                    else{
                        System.out.print(board[i][j]);
                    }
                    System.out.print(" ");
                }
            }

            if(i == 2 || i == 5){
                System.out.println("\n");
            }
            else{           
                System.out.println();
            }
        }
    }
}
