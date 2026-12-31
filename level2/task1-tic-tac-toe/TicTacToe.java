import java.util.*;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
            char turn = 'X';
            int moves = 0;
            boolean won = false;

            while (moves < 9 && !won) {
                showBoard(board);
                System.out.print("Player " + turn + ", choose a slot (1-9): ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                    continue;
                }

                int slot = sc.nextInt();

                if (slot < 1 || slot > 9 || board[slot - 1] == 'X' || board[slot - 1] == 'O') {
                    System.out.println("Slot not available. Try again.");
                    continue;
                }

                board[slot - 1] = turn;
                moves++;

                if (hasWon(board, turn)) {
                    showBoard(board);
                    System.out.println("Player " + turn + " wins!");
                    won = true;
                } else if (moves == 9) {
                    showBoard(board);
                    System.out.println("Game is a draw.");
                } else {
                    turn = (turn == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play again? (yes/no): ");
            String answer = sc.next();
            playAgain = answer.equalsIgnoreCase("yes");
        }

        sc.close();
    }

    static void showBoard(char[] b) {
        System.out.println();
        System.out.println(" " + b[0] + " | " + b[1] + " | " + b[2]);
        System.out.println("---+---+---");
        System.out.println(" " + b[3] + " | " + b[4] + " | " + b[5]);
        System.out.println("---+---+---");
        System.out.println(" " + b[6] + " | " + b[7] + " | " + b[8]);
        System.out.println();
    }

    static boolean hasWon(char[] b, char p) {
        int[][] lines = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };

        for (int[] line : lines) {
            if (b[line[0]] == p && b[line[1]] == p && b[line[2]] == p) {
                return true;
            }
        }
        return false;
    }
}
