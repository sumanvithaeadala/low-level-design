package org.CreationalPatterns.PrototypePattern.Solution;

import org.CreationalPatterns.PrototypePattern.Solution.GamePiece;

import java.util.ArrayList;
import java.util.List;

public class GameBoard implements Prototype<GameBoard> {

    List<GamePiece> gamePieces = new ArrayList<>();

    public void addGamePiece(GamePiece gamePiece) {
        gamePieces.add(gamePiece);
    }

    public List<GamePiece> getGamePieces() {
        return gamePieces;
    }

    public void showBoardState() {
        System.out.println("Current Game Board State:");
        for (GamePiece piece : gamePieces) {
            System.out.println(piece);
        }
    }

    @Override
    public GameBoard clone() {
        GameBoard clonedBoard = new GameBoard();
        for (GamePiece piece : this.gamePieces) {
            clonedBoard.addGamePiece(piece.clone());
        }
        return clonedBoard;
    }
}
