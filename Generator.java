import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;

    
/**
 * 
 */
public class Generator{

    private static long seed = 0; // TODO: Add a randomization for the seed to generate fresh games
    private static int[][] board;
    private double genVersion = 1.0;
    static Random randomization = new Random(seed);

    /** */
    public Generator(long seed){
        // this.seed = seed;
        fillBoardWithZero();
        startToFillBoard();
    }

    public Generator(){
        fillBoardWithZero();
        startToFillBoard();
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

                            if(startToFillBoard()){
                                return true;
                            }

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
        
        // System.out.println("Row:" + row);
        // System.out.println("Col:" + col);

        // Making sure each row is not in the same
        
        for(int i = 0; i < 9; i++){
            if(board[row][i] == value){
                return false;
            }
            else if(board[i][col] == value){
                return false;
            }
        }



        
        board[row][col] = value;

        // return false;


        return true;
    }

    // Fill the board with zeros :)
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
     * @param board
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
