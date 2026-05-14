package org.example;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import org.example.entity.Cell;
import org.example.entity.Player;
import org.example.entity.PlayingPieceO;
import org.example.entity.PlayingPieceX;
import org.example.enums.GameStatus;
import org.example.enums.PieceType;

public class TicTacToeGame {

  Deque<Player> players;

  Board gameBoard;

  Player winner;

  public void initializeGame() {

    // Creating 2 Players

    players = new LinkedList<>();

    PlayingPieceX crossPiece = new PlayingPieceX();

    Player player1 = new Player(
        "Player1",
        crossPiece);

    PlayingPieceO noughtsPiece = new PlayingPieceO();

    Player player2 = new Player(
        "Player2",
        noughtsPiece);

    players.add(player1);
    players.add(player2);

    // Initialize Board of size 3

    gameBoard = new Board(3);
  }

  public GameStatus startGame() {

    boolean noWinner = true;

    while (noWinner) {

      // Remove the player whose turn is
      // and also put the player back

      Player currentPlayer = players.removeFirst();

      // Get free cells

      gameBoard.printBoard();

      List<Cell> freeSpaces = gameBoard.getFreeCells();

      if (freeSpaces.isEmpty()) {

        noWinner = false;
        continue;
      }

      // Read user input

      System.out.print(
          "Player: "
              + currentPlayer.name
              + " - Please enter [row, column]: ");

      Scanner inputScanner = new Scanner(System.in);

      String s = inputScanner.nextLine();

      String[] values = s.split(",");

      int inputRow = Integer.valueOf(values[0]);

      int inputColumn = Integer.valueOf(values[1]);

      // Place piece

      boolean validMove = gameBoard.addPiece(
          inputRow,
          inputColumn,
          currentPlayer.playingPiece);

      if (!validMove) {

        System.out.println(
            "Incorrect position chosen, try again!");

        players.addFirst(currentPlayer);

        continue;
      }

      players.addLast(currentPlayer);

      // Check winner

      boolean isWinner = checkForWinner(
          inputRow,
          inputColumn,
          currentPlayer.playingPiece.pieceType);

      if (isWinner) {

        gameBoard.printBoard();

        winner = currentPlayer;
        return GameStatus.WIN;
      }
    }
    return GameStatus.DRAW;
  }

  public boolean checkForWinner(
      int row,
      int column,
      PieceType pieceType) {

    boolean rowMatch = true;

    boolean columnMatch = true;

    boolean diagonalMatch = true;

    boolean antiDiagonalMatch = true;

    // Check Row

    for (int i = 0; i < gameBoard.size; i++) {

      if (gameBoard.board[row][i] == null
          || gameBoard.board[row][i].pieceType != pieceType) {

        rowMatch = false;
        break;
      }
    }

    // Check Column

    for (int i = 0; i < gameBoard.size; i++) {

      if (gameBoard.board[i][column] == null
          || gameBoard.board[i][column].pieceType != pieceType) {

        columnMatch = false;
        break;
      }
    }

    // Check Diagonal

    for (int i = 0, j = 0; i < gameBoard.size; i++, j++) {

      if (gameBoard.board[i][j] == null
          || gameBoard.board[i][j].pieceType != pieceType) {

        diagonalMatch = false;
        break;
      }
    }

    // Check Anti-Diagonal

    for (int i = 0,
        j = gameBoard.size - 1; i < gameBoard.size; i++, j--) {

      if (gameBoard.board[i][j] == null
          || gameBoard.board[i][j].pieceType != pieceType) {

        antiDiagonalMatch = false;
        break;
      }
    }

    return rowMatch
        || columnMatch
        || diagonalMatch
        || antiDiagonalMatch;
  }
}
