import java.util.Scanner;

public class Connect4 {

    static final int ROWS = 6;
    static final int COLUMNS = 7;
    static char[][] board = new char[ROWS][COLUMNS];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initializeBoard();
        char currentPlayer = 'X';

        while (true) {
            printBoard();
            System.out.println("Player " + currentPlayer + ", choose column (0-6): ");
            int column = scanner.nextInt();

            if (column < 0 || column >= COLUMNS) {
                System.out.println("Invalid column! Try again.");
                continue;
            }

            if (!dropDisc(column, currentPlayer)) {
                System.out.println("Column full! Try another column.");
                continue;
            }

            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                break;
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        scanner.close();
    }

    static void initializeBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                board[i][j] = '.';
            }
        }
    }

    static void printBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("0 1 2 3 4 5 6");
    }

    static boolean dropDisc(int column, char player) {
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][column] == '.') {
                board[i][column] = player;
                return true;
            }
        }
        return false;
    }

    static boolean checkWin(char player) {

        // Horizontal
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS - 3; j++) {
                if (board[i][j] == player &&
                    board[i][j + 1] == player &&
                    board[i][j + 2] == player &&
                    board[i][j + 3] == player)
                    return true;
            }
        }

        // Vertical
        for (int i = 0; i < ROWS - 3; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                if (board[i][j] == player &&
                    board[i + 1][j] == player &&
                    board[i + 2][j] == player &&
                    board[i + 3][j] == player)
                    return true;
            }
        }

        // Diagonal (Bottom-left to Top-right)
        for (int i = 3; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS - 3; j++) {
                if (board[i][j] == player &&
                    board[i - 1][j + 1] == player &&
                    board[i - 2][j + 2] == player &&
                    board[i - 3][j + 3] == player)
                    return true;
            }
        }

        // Diagonal (Top-left to Bottom-right)
        for (int i = 0; i < ROWS - 3; i++) {
            for (int j = 0; j < COLUMNS - 3; j++) {
                if (board[i][j] == player &&
                    board[i + 1][j + 1] == player &&
                    board[i + 2][j + 2] == player &&
                    board[i + 3][j + 3] == player)
                    return true;
            }
        }

        return false;
    }

    static boolean isBoardFull() {
        for (int j = 0; j < COLUMNS; j++) {
            if (board[0][j] == '.')
                return false;
        }
        return true;
    }
}
