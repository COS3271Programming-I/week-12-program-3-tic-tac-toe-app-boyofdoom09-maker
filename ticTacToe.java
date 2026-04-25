package test;

import java.util.Scanner;

class TTT {

    static Scanner userinput = new Scanner(System.in);

    char[][] board = {
            {'.', '.', '.'},
            {'.', '.', '.'},
            {'.', '.', '.'}
    };

    int turn = 1;
    char player = 'X';

    public void printBoard() {
        System.out.println("");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void move(int i, int j) {
        board[i][j] = player;
        turn++;
    }

    public void unDoMove(int i, int j) {
        board[i][j] = '.';
        turn--;
    }

    public void switchPlayers() {
        if (player == 'X') player = 'O';
        else player = 'X';
    }

    public boolean isLegal(int i, int j) {
        return board[i][j] == '.';
    }

    public boolean winner() {
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == board[i][1] &&
                board[i][1] == board[i][2] &&
                board[i][0] != '.') return true;

            if (board[0][i] == board[1][i] &&
                board[1][i] == board[2][i] &&
                board[0][i] != '.') return true;
        }

        if (board[0][0] == board[1][1] &&
            board[1][1] == board[2][2] &&
            board[0][0] != '.') return true;

        if (board[2][0] == board[1][1] &&
            board[1][1] == board[0][2] &&
            board[2][0] != '.') return true;

        return false;
    }

    public void human() {
        int i, j;
        boolean test = false;

        while (!test) {
            System.out.println("\nEnter row and column (1-3): ");
            i = userinput.nextInt();
            j = userinput.nextInt();
            userinput.nextLine();

            if (isLegal(i - 1, j - 1)) {
                move(i - 1, j - 1);
                test = true;
            }
        }
    }

    // ✅ FIXED AI (no switchPlayers corruption)
    public void ai() {
        int i, j;

        System.out.println("AI is moving...");

        // 1. WIN if possible
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                if (isLegal(i, j)) {
                    move(i, j);
                    if (winner()) return;
                    unDoMove(i, j);
                }
            }
        }

        // 2. BLOCK opponent (safe simulation using temp board logic)
        char original = player;
        player = (player == 'X') ? 'O' : 'X';

        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                if (isLegal(i, j)) {
                    move(i, j);
                    if (winner()) {
                        unDoMove(i, j);
                        player = original;
                        move(i, j);
                        return;
                    }
                    unDoMove(i, j);
                }
            }
        }

        player = original;

        // 3. Center
        if (isLegal(1, 1)) {
            move(1, 1);
            return;
        }

        // 4. Corners
        if (isLegal(0, 0)) { move(0, 0); return; }
        if (isLegal(0, 2)) { move(0, 2); return; }
        if (isLegal(2, 0)) { move(2, 0); return; }
        if (isLegal(2, 2)) { move(2, 2); return; }

        // 5. Edges
        if (isLegal(0, 1)) { move(0, 1); return; }
        if (isLegal(1, 0)) { move(1, 0); return; }
        if (isLegal(1, 2)) { move(1, 2); return; }
        if (isLegal(2, 1)) { move(2, 1); return; }

        // 6. Random fallback
        while (true) {
            i = (int)(Math.random() * 3);
            j = (int)(Math.random() * 3);
            if (isLegal(i, j)) {
                move(i, j);
                return;
            }
        }
    }
}

public class Im {

    public static void main(String[] args) {

        TTT game = new TTT();

        game.printBoard();

        while (true) {

            game.human();
            game.printBoard();

            if (game.winner()) {
                System.out.println("\nWinner: " + game.player);
                break;
            }
            game.switchPlayers();

            game.ai();
            game.printBoard();

            if (game.winner()) {
                System.out.println("\nWinner: " + game.player);
                break;
            }

            game.switchPlayers();

            // check draw
            boolean full = true;
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    if (game.board[r][c] == '.') full = false;
                }
            }
            if (full) {
                System.out.println("\nCat Game.");
                break;
            }}}}
