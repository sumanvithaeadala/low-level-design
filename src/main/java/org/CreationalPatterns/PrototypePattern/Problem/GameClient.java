package org.CreationalPatterns.PrototypePattern.Problem;

public class GameClient {

    public static void main(String[] args) {
        GameBoard gameBoard = new GameBoard();

        GamePiece piece1 = new GamePiece("Red", "A1");
        GamePiece piece2 = new GamePiece("Blue", "B2");

        gameBoard.addGamePiece(piece1);
        gameBoard.addGamePiece(piece2);

        gameBoard.showBoardState();

        //Checkpoint 1: Change the color of piece1
        piece1.setColor("Green");
        System.out.println("\nAfter changing the color of piece1:");
        gameBoard.showBoardState();

        //copy the state of board to new object copiedBoard
        GameBoard copiedBoard = new GameBoard();
        for (GamePiece piece : gameBoard.getGamePieces()) {
            copiedBoard.addGamePiece(new GamePiece(piece.getColor(), piece.getPosition()));
        }

        // we need to create many copies of the board, it may lead to mistakes and inconsistencies in the game state. For example, if we change the color of piece1 in the original board, it will also change in the copied board, which is not what we want

    }
}
