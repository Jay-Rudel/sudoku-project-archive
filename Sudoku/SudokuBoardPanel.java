package Sudoku;

// Game imports
import Sudoku.OfficialBoard;
import Sudoku.GameBoardPiece;

// J* imports
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// Colors
import java.awt.BorderLayout;
import java.awt.Color; // To mark if something is read
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

// 
import java.awt.event.ActionEvent; // being able to place a number
import java.awt.event.ActionListener;

public class SudokuBoardPanel extends JPanel{
    //Instance Variables
    private GameBoardPiece gameBoard[][];
    private int gameMisses; // Resets every new Game

    private JLabel difficulty; // Displays what dificulty it is

    private JButton newGame; // Starts a new game after a popup asking for a new difficulty

    // generator stuffs
    private OfficialBoard curGenerator;

    
    
    /** Public constructor for the game :) */
    public SudokuBoardPanel(){
        this.setLayout(new BorderLayout());
        this.setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Sudoku", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        this.add(title, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(9, 9));
        gridPanel.setBackground(Color.WHITE);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        gameBoard = new GameBoardPiece[9][9];

        for(int row = 0; row < 9; row++){
            for(int col = 0; col < 9; col++){
                GameBoardPiece tile = new GameBoardPiece();
                tile.setFocusable(false);
                tile.setBackground(Color.WHITE);
                tile.setPreferredSize(new Dimension(55, 55));
                tile.setFont(new Font("SansSerif", Font.PLAIN, 20));

                int top = (row % 3 == 0) ? 3 : 1;
                int left = (col % 3 == 0) ? 3 : 1;
                int bottom = ((row + 1) % 3 == 0) ? 3 : 1;
                int right = ((col + 1) % 3 == 0) ? 3 : 1;

                tile.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, Color.BLACK));

                gameBoard[row][col] = tile;
                gridPanel.add(tile);
            }
        }
        genTime("E"); //initial setup

        populateBoard(); // Board does get initally created but doesnt fill board and display yet...

        this.add(gridPanel, BorderLayout.CENTER);
    }
        
// +=================================================================================+

    /**
     * Only run this one if not making a connection board
     */
    private void genTime(String difficulty){
        curGenerator = new OfficialBoard(difficulty);
        newGame();
    }

    /**
     * Only run this one for making a copy of a board to run together
     * @param seed
     */
    private void genTime(String difficulty, long seed){
        curGenerator = new OfficialBoard(difficulty, seed); //
        newGame();
    }


    private void populateBoard(){
        for(int row = 0; row < 9; row++){
            for(int col = 0; col < 9; col++){
                // Time to check to see if the hint is visible or not

                if(gameBoard[row][col].getIsVisble()){
                    gameBoard[row][col].setText(String.valueOf(gameBoard[row][col].getCorrectValue()));
                }
                else{
                    gameBoard[row][col].setText("");
                }
            }
        }
    }

    // Helper methods //

    /**
     * Sets the board to be empty
     */
    private void validateBoard(){
        int[][] solved = curGenerator.solvedBoard();
        int[][] tilesRem = curGenerator.unsolvedBoard();

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                GameBoardPiece tile = gameBoard[i][j];

                if(tilesRem[i][j] != 0){
                    tile.setCorrectValue(solved[i][j]); // should show visible 
                    tile.setIsCorrect(true);
                    tile.setIsVisble(true);
                }
            }
        }
    }

    /**
     * Resets the board to be empty and ready for a new game
     */
    private void makeBoardEmpty(){
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                GameBoardPiece tile = gameBoard[i][j];
                tile.setCorrectValue(0);
                tile.setUserValue(0);
                tile.setIsCorrect(false);
                tile.setIsVisble(false);
            }
        }
    }

    /**
     * Resets the game allowing for a new selection to be choosen for difficulty
     */
    private void newGame(){
        gameMisses = 0;
        makeBoardEmpty();
        validateBoard(); // creates and makes a brand new game :)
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
