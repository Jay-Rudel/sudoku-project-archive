import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
 
/**
 * 
 * @author Jay Rudel
 */
public class Generator{

    private static long seed = 0; // TODO: Add a randomization for the seed to generate fresh games
    private static int[][] board; // TODO: remove static instances through the file
    private String genVersion = "Generation Version: 1.0";
    static Random randomization = new Random(seed);

    /** 
    * TODO: Add the constructors javadoc 
    */
    public Generator(long seed){
        // this.seed = seed;
        fillBoardWithZero();
        startToFillBoard();
    }

    /**
     * TODO: Add the constructors javadoc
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
    
    /**
     * TODO: this is going to be removed as its for testing purpose only
     * TODO: remove all static refrences as well.
     */
    public static void main(String[] args) {        
        fillBoardWithZero();
        startToFillBoard();





        boardCheck();
    }

    private static boolean startToFillBoard(){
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

    private static boolean isValid(int row, int col, int value){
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
    private static void fillBoardWithZero(){
        board = new int[9][9];

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                board[i][j] = 0;
            }
        }
    }

    /**
     * Just a private board check to see what we are working with
     * TODO: Probably remove this function outside this file?
     */
    private static void boardCheck(){
        System.out.println();

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(j == 2 || j == 5){
                    System.out.print(board[i][j] + " | ");
                }
                else{
                    System.out.print(board[i][j] + " ");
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
