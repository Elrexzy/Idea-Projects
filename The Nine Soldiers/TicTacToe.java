import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[][] board = {
            {"1", "2", "3"},
            {"4", "5", "6"},
            {"7", "8", "9"}
        };

        // Display the initial board
        for (int index = 0; index < 3; index++) {
            System.out.println(board[index][0] + " | " + board[index][1] + " | " + board[index][2]);

            if (index < 2) {
                System.out.println("---+---+---");
            }
        }

        for (int move = 1; move <= 9; move++) {

            String player;

            if (move % 2 != 0) {
                player = "X";
            } else {
                player = "O";
            }

            System.out.print("Player " + player + ", select a position (1-9): ");
            int position = input.nextInt();

            int row = (position - 1) / 3;
            int column = (position - 1) % 3;

       
            board[row][column] = player;

           
            for (int index = 0; index < 3; index++) {

                System.out.println(board[index][0] + " | " + board[index][1] + " | " + board[index][2]);

                if (index < 2) {
                    System.out.println("---+---+---");
                }

            }

        }

        System.out.println("Game completed!");

    }
}
