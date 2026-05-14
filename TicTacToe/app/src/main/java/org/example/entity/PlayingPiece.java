package org.example.entity;

import org.example.enums.PieceType;

public class PlayingPiece {
  public PieceType pieceType;

  public PlayingPiece(PieceType pieceType) {
    this.pieceType = pieceType;
  }

  public PieceType getPieceType() {
    return pieceType;
  }
}
