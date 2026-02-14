package Sudoku;

import javax.swing.JFrame;

public class SudokuGUI {
    public static void main(String[] args){
        JFrame sudokuBoard = new JFrame("sudokuBoard");

        //On clicking X shuts down the program
        sudokuBoard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SudokuBoardPanel panel = new SudokuBoardPanel();
        // sudokuBoard.getContentPane().add(panel);

        //Setting it all up and making sure it works
        sudokuBoard.pack();
        sudokuBoard.setVisible(true);
    }
}
