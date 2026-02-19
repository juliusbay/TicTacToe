import java.util.List;

public class MinMaxAI {

    private int maxDepth;

    public MinMaxAI(int depth) {
        this.maxDepth = depth;
    }

    private int minMax(Game game, int depth, boolean isMaximizing, char aiPlayer) {

        char opponent = (aiPlayer == 'X') ? 'O' : 'X';

        // Endgame check
        if (game.isWinner(aiPlayer))
            return 1000+depth;

        if (game.isWinner(opponent))
            return -1000-depth;

        if (game.isFull())
            return 0;

        if (depth == 0)
            return evaluate(game, aiPlayer);

        // Max player
        if (isMaximizing) {

            int bestScore = Integer.MIN_VALUE;

            for (int[] move : game.getAvailableMoves()) {

                game.makeMove(move[0], move[1], aiPlayer);

                int score = minMax(game, depth - 1, false, aiPlayer);

                game.undoMove(move[0], move[1]);

                bestScore = Math.max(bestScore, score);
            }

            return bestScore;
        }

        // Min player
        else {

            int bestScore = Integer.MAX_VALUE;

            for (int[] move : game.getAvailableMoves()) {

                game.makeMove(move[0], move[1], opponent);

                int score = minMax(game, depth - 1, true, aiPlayer);

                game.undoMove(move[0], move[1]);

                bestScore = Math.min(bestScore, score);
            }

            return bestScore;
        }
    }

    private int evaluate(Game game, char aiPlayer) {

        char opponent = (aiPlayer == 'X') ? 'O' : 'X';

        int[][] weights = {
                {3, 2, 3},
                {2, 4, 2},
                {3, 2, 3}
        };

        int score = 0;
        char[][] board = game.getBoard();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] == aiPlayer)
                    score += weights[i][j];

                if (board[i][j] == opponent)
                    score -= weights[i][j];
            }
        }

        return score;
    }


    public int[] findBestMove(Game game, char aiPlayer) {

        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = null;

        List<int[]> moves = game.getAvailableMoves();

        for (int[] move : moves) {

            game.makeMove(move[0], move[1], aiPlayer);

            int score = alphaBeta(game, maxDepth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, false, aiPlayer);


            game.undoMove(move[0], move[1]);

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }

        return bestMove;
    }


    private int alphaBeta(Game game,
                      int depth,
                      int alpha,
                      int beta,
                      boolean isMaximizing,
                      char aiPlayer) {

    char opponent = (aiPlayer == 'X') ? 'O' : 'X';

    // Terminal
    if (game.isWinner(aiPlayer))
        return 1000 + depth;

    if (game.isWinner(opponent))
        return -1000 - depth;

    if (game.isFull())
        return 0;

    if (depth == 0)
        return evaluate(game, aiPlayer);

    // MAX
    if (isMaximizing) {

        int bestScore = Integer.MIN_VALUE;

        for (int[] move : game.getAvailableMoves()) {

            game.makeMove(move[0], move[1], aiPlayer);

            int score = alphaBeta(game, depth - 1, alpha, beta, false, aiPlayer);

            game.undoMove(move[0], move[1]);

            bestScore = Math.max(bestScore, score);
            alpha = Math.max(alpha, score);

            if (beta <= alpha)
                break; // Cutoff
        }

        return bestScore;
    }

    // MIN
    else {

        int bestScore = Integer.MAX_VALUE;

        for (int[] move : game.getAvailableMoves()) {

            game.makeMove(move[0], move[1], opponent);

            int score = alphaBeta(game, depth - 1, alpha, beta, true, aiPlayer);

            game.undoMove(move[0], move[1]);

            bestScore = Math.min(bestScore, score);
            beta = Math.min(beta, score);

            if (beta <= alpha)
                break; //Cutoff
        }

        return bestScore;
    }
}



    
}
