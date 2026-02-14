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

    
    
    /** Public constructor for the game :) */
    public SudokuBoardPanel(){

    }

// +=================================================================================+









    // Helper methods //

    /**
     * Sets the board to be empty
     */
    private void setBoard(){

    }

    /**
     * Resets the game allowing for a new selection to be choosen for difficulty
     */
    private void newGame(){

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
