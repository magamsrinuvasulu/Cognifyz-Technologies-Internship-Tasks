import java.util.Scanner;
public class TicTacToe{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = new char[3][3];
        char player = 'X';
        boolean gameOver;
        String playAgain;

        do {
            // Initialize board
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = ' ';
                }
            }

            gameOver = false;
            int moves = 0;

            while (!gameOver) {
                // Display board
                System.out.println("\nGame Board:");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        System.out.print(board[i][j] + " ");
                        if (j < 2) System.out.print("| ");
                    }
                    System.out.println();
                    if (i < 2) System.out.println("---------");
                }

                // Get player move
                System.out.println("Player " + player + ", enter row and column (0-2):");
                int row = sc.nextInt();
                int col = sc.nextInt();

                if (row < 0 || row > 2 || col < 0 || col > 2 ||
                    board[row][col] != ' ') {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }

                board[row][col] = player;
                moves++;

                // Check winning condition
                for (int i = 0; i < 3; i++) {
                    if (board[i][0] == player && board[i][1] == player && board[i][2] == player ||
                        board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                        gameOver = true;
                    }
                }

                if (board[0][0] == player && board[1][1] == player && board[2][2] == player ||
                    board[0][2] == player && board[1][1] == player && board[2][0] == player) {
                    gameOver = true;
                }

                if (gameOver) {
                    System.out.println("Player " + player + " wins!");
                } else if (moves == 9) {
                    System.out.println("Game is a draw!");
                    gameOver = true;
                } else {
                    player = (player == 'X') ? 'O' : 'X';
                }
            }

            // Ask to play again
            System.out.println("Do you want to play again? (yes/no)");
            playAgain = sc.next();

            player = 'X';

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}