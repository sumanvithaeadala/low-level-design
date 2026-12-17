package org.CreationalPatterns.PrototypePattern.Problem;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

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
}
