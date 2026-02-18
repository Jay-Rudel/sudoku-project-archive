package Sudoku;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Runs through the official board, removes a total number of tiles and returns the board in an "unsolved" unique state
 */
public class OfficialBoard {
    // A unsolved and a solved board for the game user
    private int board[][];
    private int solved[][];

    // Private variables used inside this file.
    private Random rng; // seed comes from the seed generator :)
    private int numSolutions; // unneeded

    // Private holders for Versions and Seed
    private String remVers = "Removal Version is: 1.0";
    private String genVer;
    private long seed;

    public OfficialBoard(String difficulty){ 
        Generator gen = new Generator();
        board = gen.getBoard();
        solved = gen.getBoard();

        seed = gen.getSeed();
        rng = new Random(seed); 

        genVer = gen.getVersion(); // Gives me the Gen version

        int dif = whatDifficulty(difficulty);

        removeTiles(dif);
    }

    public OfficialBoard(String difficulty, long seed){
        Generator gen = new Generator(seed);
        board = gen.getBoard();
        solved = gen.getBoard();

        rng = new Random(seed); 

        genVer = gen.getVersion(); // Gives me the Gen version

        int dif = whatDifficulty(difficulty);

        removeTiles(dif);
    }

    // Getters

    /**
     * Returns the GenVersion
     * @return
     */
    public String genVersion(){
        return genVer;
    }

    /**
     * Returns the remVersion
     * @return
     */
    public String remVersion(){
        return remVers;
    }

    /**
     * Gives the total versions of both the genVersion and remVersion
     */
    public String totalVersions(){
        String tempString = "";
        tempString += genVer + "\n" + remVers;
        tempString += "Seed: " + seed;

        return tempString;
    }

    /**
     * Solved board to view as a check
     * @return
     */
    public int[][] solvedBoard(){
        int[][] copyBoard = new int[9][9];

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                copyBoard[i][j] = solved[i][j];
            }
        }
        return copyBoard;
    }

    /**
     * Unsolved board to help 
     * @return
     */
    public int[][] unsolvedBoard(){
        int[][] copyBoard = new int[9][9];

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                copyBoard[i][j] = board[i][j];
            }
        }
        return copyBoard;
    }

    /**
     * Returns the seed for someone that so we can see what is going on.
     * @return
     */
    public long seed(){
        return seed;
    }

    // ========================================= //

    /**
     * Counts the total number of empty cells left on the board
     * @param copyBoard
     * @return
     */
    private int numEmptyCells(int copyBoard[][]){
        int returnVal = 0;

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(copyBoard[i][j] == 0) returnVal++;
            }
        }

        return returnVal;
    }

    /**
     * Different then the isValid from generator because it takes a copy of the board to run through
     * @param copyBoard
     * @param row
     * @param col
     * @param value
     * @return true if valid else false
     */
    private boolean isValid(int copyBoard[][], int row, int col, int value){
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

    /**
     * A housing unit to check to see if the board is unique and has only one solution.
     * @return True if only one solution
     */
    private boolean validBoard(){
        numSolutions = 0;

        validRecursiveSolve(board);

        if(numSolutions != 1){
            return false;
        }
        return true;
    }

    /**
     * Recurisve map to see if there is more than one solution to the board.
     * @param copyBoard the unit board, just acts as a fake to make sure it still works
     */
    private void validRecursiveSolve(int copyBoard[][]){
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

    /**
     * Total tiles that will be removed
     * @param numberToRemove total number to remove
     */
    private void removeTiles(int numberToRemove){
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

    /**
     * E -> Easy: 37-43
     * Me -> Medium: 44-46
     * H -> Hard: 47-50
     * X -> Expert: 51-53
     * Ma -> Master: 54-56
     * GM -> GrandMaster: 52-56
     * 
     * @param dif
     * @return
     */
    private int whatDifficulty(String dif){
        int returnVal = 0;

        switch (dif) {
            case "E": // Easy
                returnVal = 37 + rng.nextInt(7); // Can add 0-6
                break;
        
            case "Me": // Medium
                returnVal = 44 + rng.nextInt(3); // Can add 0-2
                break;

            case "H": // Hard
                returnVal = 47 + rng.nextInt(4); // Can add 0-3
                break;
            
            case "X": // Expert
                returnVal = 51 + rng.nextInt(3); // Can add 0-2
                break;

            case "Ma": // Master 
                returnVal = 54 + rng.nextInt(3); // Can add 0-2
                break;

            case "GM": // GrandMaster
                returnVal = 52 + rng.nextInt(3); // Can add 0-3
                break;
        }

        return returnVal;
    }
}
