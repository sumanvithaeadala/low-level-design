package org.CreationalPatterns.PrototypePattern.Solution;

import org.CreationalPatterns.PrototypePattern.Solution.GameBoard;
import org.CreationalPatterns.PrototypePattern.Solution.GamePiece;

public class WithPrototype {

    public static void main(String[] args) {
        org.CreationalPatterns.PrototypePattern.Solution.GameBoard gameBoard = new org.CreationalPatterns.PrototypePattern.Solution.GameBoard();

        org.CreationalPatterns.PrototypePattern.Solution.GamePiece piece1 = new org.CreationalPatterns.PrototypePattern.Solution.GamePiece("Red", "A1");
        org.CreationalPatterns.PrototypePattern.Solution.GamePiece piece2 = new org.CreationalPatterns.PrototypePattern.Solution.GamePiece("Blue", "B2");

        gameBoard.addGamePiece(piece1);
        gameBoard.addGamePiece(piece2);

        gameBoard.showBoardState();

        org.CreationalPatterns.PrototypePattern.Solution.GameBoard clonedBoard = gameBoard.clone();
        clonedBoard.showBoardState();


        // By using the prototype pattern, we can create a new game board by cloning an existing one,
        // which is more efficient than creating a new board from scratch.

    }
}
