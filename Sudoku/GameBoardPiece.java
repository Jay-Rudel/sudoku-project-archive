package Sudoku;

import javax.swing.JButton;

/**
 * Future update use maybe??
 * @author Jay Rudel
 */
public class GameBoardPiece extends JButton{
    private boolean isVisble;
    private boolean isCorrect;
    private int correctValue;
    private int userValue;

    /**
     * Creates a brand new Game Piece. Holding information for back end and display
     */
    public GameBoardPiece(){
        isVisble = false;
        isCorrect = false;
        correctValue = 0; // No input;
        userValue = 0; // No input
    }
    
    /**
     * Creates a brand new game piece
     * @param value Auto stores this as the correct value for the game piece
     */
    public GameBoardPiece(int value){
        super();
        correctValue = value;
    }
    
    // Setters //

    /**
    * Sets the correct value of that game piece
    * @param value Correct answer
    */ 
    public void setCorrectValue(int value){
        correctValue = value;
    }
    
    /**
     * Set what the user inputed
     * @param value user input
     */
    public void setUserValue(int value){
        userValue = value;
    }

    /**
     * Set if the answer is visble on the game board
     * @param type True or False
     */
    public void setIsVisble(boolean type){
        isVisble = type;
    }

    /**
     * Manually set if its true or false
     * @param type True or False
     */
    public void setIsCorrect(boolean type){
        isCorrect = type;
    }

    // Getters //

    /**
     * 
     * @return
     */
    public int getCorrectValue(){
        return correctValue;
    }

    /**
     * Gets what the user inputed for that square
     * @return User Value
     */
    public int getUserValue(){
        return userValue;
    }

    /**
     * Checks to see if the User's answer is visble
     * @return
     */
    public boolean getIsVisble(){
        return isVisble;
    }

    /**
     * Checks to se if the users answer matches the correct value
     * @return
     */
    public boolean getIsCorrect(){
        if(userValue == correctValue) isCorrect = true;
        else isCorrect = false;

        return isCorrect;
    }
}
