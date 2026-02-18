package Sudoku;

// Game imports
import Sudoku.OfficialBoard;
import Sudoku.GameBoardPiece;

// J* imports
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// Colors
import java.awt.Color; // To mark if something is read

// 
import java.awt.event.ActionEvent; // being able to place a number
import java.awt.event.ActionListener;

public class SudokuBoardPanel extends JPanel{
    //Instance Variables
    private GameBoardPiece gameBoard[][];
    private int gameMisses; // Resets ever new Game

    private JLabel difficulty; // Displays what dificulty it is

    private JButton newGame; // Starts a new game after a popup asking for a new difficulty

    // generator stuffs
    private OfficialBoard curGenerator;

    
    
    /** Public constructor for the game :) */
    public SudokuBoardPanel(){
    
    }


// +=================================================================================+

    /**
     * Only run this one if not making a connection board
     */
    private void genTime(){
        curGenerator = new Generator();

        newGame();
    }

    /**
     * Only run this one for making a copy of a board to run together
     * @param seed
     */
    private void genTime(long seed){
        curGenerator = new OfficialBoard(); //

        newGame();
    }






    // Helper methods //

    /**
     * Sets the board to be empty
     */
    private void setEmptyBoard(){
        gameBoard = new GameBoardPiece[9][9];
        gameMisses = 0;

        int[][] solved = curGenerator.solvedBoard();
        int[][] tilesRem = curGenerator.unsolvedBoard();

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                gameBoard[i][j] = new GameBoardPiece(solved[i][j]);
                if(tilesRem[i][j] != 0){
                    gameBoard[i][j].setUserValue(solved[i][j]); // should show visible 
                    gameBoard[i][j].setIsCorrect(true);
                    gameBoard[i][j].setIsVisble(true);
                }
                else{
                    gameBoard[i][j].setUserValue(0);
                }
            }
        }
    }

    /**
     * Resets the game allowing for a new selection to be choosen for difficulty
     */
    private void newGame(){
        setEmptyBoard(); // creates and makes a brand new game :)
    }

// +=================================================================================+

    /**
     * Detects if a valid tile gets clicked
     * 
     */
    private class GameGridListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            
        }
    }

    /**
     * Detects if the player would like to start a new game
     * If clicked resets the board.
     */
    private class newGameButtonListener implements ActionListener {
    
        @Override
        public void actionPerformed(ActionEvent e){
            try{
                
                
            }
            catch(Exception alpha){
                
            }
        }
    }
}
