import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Game game = new Game();

        System.out.println("Welcome to Tic Tac Toe!");

        // Choose depth
        System.out.print("Enter search depth (1-9): ");
        int depth = scanner.nextInt();

        MinMaxAI ai = new MinMaxAI(depth);

        // Choose side
        System.out.print("Do you want to be X or O? ");
        char human = scanner.next().toUpperCase().charAt(0);

        char computer = (human == 'X') ? 'O' : 'X';
        char currentPlayer = 'X';

        printBoard(game);

        while (!game.isTerminal()) {

            if (currentPlayer == human) {

                boolean validMove = false;

                while (!validMove) {

                    System.out.print("Enter row (1-3): ");
                    int row = scanner.nextInt()-1;

                    System.out.print("Enter col (1-3): ");
                    int col = scanner.nextInt()-1;

                    validMove = game.makeMove(row, col, human);

                    if (!validMove) {
                        System.out.println("Invalid move. Try again.");
                    }
                }
            } else {

                System.out.println("AI is thinking...");
                int[] move = ai.findBestMove(game, computer);

                game.makeMove(move[0], move[1], computer);
            }

            printBoard(game);

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        // Game ended
        if (game.isWinner(human)) {
            System.out.println("You win!");
        } else if (game.isWinner(computer)) {
            System.out.println("AI wins!");
        } else {
            System.out.println("It's a draw!");
        }

        scanner.close();
    }

    private static void printBoard(Game game) {

        char[][] board = game.getBoard();

        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();

            if (i < 2)
                System.out.println("---+---+---");
        }

        System.out.println();
    }
}
