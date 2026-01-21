import java.util.Scanner;

public class Main {
    private static final int SIZE = 3;
    private static final char EMPTY = ' ';

    private final char[][] board = new char[SIZE][SIZE];
    private char currentPlayer = 'X';
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().start();
    }

    private void start() {
        System.out.println("Welcome to Tic Tac Toe!");
        do {
            resetBoard();
            playOneGame();
        } while (askPlayAgain());
        System.out.println("Thanks for playing.");
    }

    private void resetBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                board[r][c] = EMPTY;
            }
        }
        currentPlayer = 'X';
    }

    private void playOneGame() {
        while (true) {
            printBoard();
            int[] move = promptForMove();
            board[move[0]][move[1]] = currentPlayer;

            if (hasWinner(move[0], move[1])) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                return;
            }
            if (isDraw()) {
                printBoard();
                System.out.println("It's a draw.");
                return;
            }
            switchPlayer();
        }
    }

    private void printBoard() {
        System.out.println();
        System.out.println("  1 2 3");
        for (int r = 0; r < SIZE; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < SIZE; c++) {
                System.out.print(board[r][c]);
                if (c < SIZE - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (r < SIZE - 1) {
                System.out.println("  -----");
            }
        }
        System.out.println();
    }

    private int[] promptForMove() {
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter row and column (1-3 1-3): ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Please enter two numbers separated by space.");
                continue;
            }
            try {
                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);
                if (isValidMove(row - 1, col - 1)) {
                    return new int[]{row - 1, col - 1};
                }
                System.out.println("That square is taken or out of range. Try again.");
            } catch (NumberFormatException ex) {
                System.out.println("Only numbers 1-3 are allowed.");
            }
        }
    }

    private boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE
                && col >= 0 && col < SIZE
                && board[row][col] == EMPTY;
    }

    private boolean hasWinner(int lastRow, int lastCol) {
        char mark = board[lastRow][lastCol];
        boolean rowWin = true;
        boolean colWin = true;
        for (int i = 0; i < SIZE; i++) {
            rowWin &= board[lastRow][i] == mark;
            colWin &= board[i][lastCol] == mark;
        }
        if (rowWin || colWin) {
            return true;
        }

        if (lastRow == lastCol) {
            boolean diag = true;
            for (int i = 0; i < SIZE; i++) {
                diag &= board[i][i] == mark;
            }
            if (diag) {
                return true;
            }
        }

        if (lastRow + lastCol == SIZE - 1) {
            boolean antiDiag = true;
            for (int i = 0; i < SIZE; i++) {
                antiDiag &= board[i][SIZE - 1 - i] == mark;
            }
            if (antiDiag) {
                return true;
            }
        }

        return false;
    }

    private boolean isDraw() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private void switchPlayer() {
        currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
    }

    private boolean askPlayAgain() {
        while (true) {
            System.out.print("Play again? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.startsWith("y")) {
                return true;
            }
            if (response.startsWith("n")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }
}

