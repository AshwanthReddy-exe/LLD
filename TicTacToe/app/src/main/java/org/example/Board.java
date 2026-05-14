package org.example;

import org.example.entity.Cell;
import org.example.entity.PlayingPiece;

import java.util.ArrayList;
import java.util.List;

public class Board {

  public final int size;

  public final PlayingPiece[][] board;

  public Board(int size) {

    this.size = size;
    this.board = new PlayingPiece[size][size];
  }

  public boolean addPiece(
      int row,
      int column,
      PlayingPiece playingPiece) {

    if (row < 0 || row >= size
        || column < 0
        || column >= size) {

      return false;
    }

    if (board[row][column] != null) {
      return false;
    }

    board[row][column] = playingPiece;

    return true;
  }

  public List<Cell> getFreeCells() {

    List<Cell> freeCells = new ArrayList<>();

    for (int i = 0; i < size; i++) {

      for (int j = 0; j < size; j++) {

        if (board[i][j] == null) {

          freeCells.add(
              new Cell(i, j));
        }
      }
    }

    return freeCells;
  }

  public void printBoard() {

    for (int i = 0; i < size; i++) {

      for (int j = 0; j < size; j++) {

        if (board[i][j] != null) {

          System.out.print(
              board[i][j]
                  .getPieceType()
                  .name());

        } else {

          System.out.print(" ");
        }

        if (j < size - 1) {
          System.out.print(" | ");
        }
      }

      System.out.println();
    }
  }
}
