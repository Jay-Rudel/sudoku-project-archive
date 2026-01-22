package Sudoku;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
 
/**
 * 
 * @author Jay Rudel
 */
public class Generator{

    private long seed = 0; // TODO: Add a randomization for the seed to generate fresh games
    private int[][] board; 
    private String genVersion = "Generation Version: 1.0";

    Random randomization = new Random(seed);

    /** 
    * Creates a brand new board with a selected seed. 
    * This Seed is given by the user. 
    * 
    * This is for Testing purposes only
    */
    public Generator(long seed){
        // this.seed = seed;
        fillBoardWithZero();
        startToFillBoard();
    }

    /**
     * Makes a brand new Sudoku board, with a random seed. 
     * 
     * The seed can be gotten with getSeed() and can be used for debugging and reports
     */
    public Generator(){
        fillBoardWithZero();
        startToFillBoard();
    }

    /**
     * ASks the generator what version we are using.
     * @return The current Game Version
     */
    public String getVersion(){
        return genVersion;
    }

    /**
     * Asks the generator what the seed the Generator used to make the provided board
     * @return
     */
    public long getSeed(){
        return seed;
    }

    /**
     * Returns the game board so it can beused outside of the generator entirely
     * @return the board
     */
    public int[][] getBoard(){
        return board;
    }
    
    private boolean startToFillBoard(){
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(board[i][j] == 0){
                    List<Integer> numbers = new ArrayList<>();

                    for(int k = 1; k <= 9; k++){
                        numbers.add(k);
                    }

                    Collections.shuffle(numbers, randomization); // This shuffles numbers every time the same

                    for(int num : numbers){
                        if(isValid(i, j, num)){
                            board[i][j] = num;

                            if(startToFillBoard()) return true;

                            board[i][j] = 0;
                        }
                    }

                    return false; // back track
                }
            }
        }
        return true;
    }

    private boolean isValid(int row, int col, int value){
        // Horizontal and vertical Check
        for(int i = 0; i < 9; i++){
            if(board[i][col] == value) return false; // Horizontal Check
            else if(board[row][i] == value) return false; // Vertical Check
        }

        // Get the starting spot of the row and col for box check (3 / 3) = 0 * 3 = 0 (in the top row)
        int rowStart = (row / 3) * 3;
        int colStart = (col / 3) * 3;

        // Box Check
        for(int c = rowStart; c < rowStart + 3; c++){
            for(int r = colStart; r < colStart + 3; r++){
                if(board[c][r] == value) return false;
            }
        }

        board[row][col] = value;

        return true;
    }

    /**
     * Properly create the board and then fill all spots with zeros.
     */
    private void fillBoardWithZero(){
        board = new int[9][9];

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                board[i][j] = 0;
            }
        }
    }


    // Below is for testing only and has been commented out for now. 1/22/26 - TODO: Remove in the future
    // private static void boardCheck(){
    //     System.out.println();

    //     for(int i = 0; i < 9; i++){
    //         for(int j = 0; j < 9; j++){
    //             if(j == 2 || j == 5){
    //                 System.out.print(board[i][j] + " | ");
    //             }
    //             else{
    //                 System.out.print(board[i][j] + " ");
    //             }
    //         }

    //         if(i == 2 || i == 5){
    //             System.out.println("\n");
    //         }
    //         else{           
    //             System.out.println();
    //         }
    //     }
    // }

    // public static void main(String[] args) {        
    //     fillBoardWithZero();
    //     startToFillBoard();
    //     boardCheck();
    // }

}
