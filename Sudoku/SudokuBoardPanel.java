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
    private int gameMisses; // Resets ever new Game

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

        this.add(gridPanel, BorderLayout.CENTER);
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
