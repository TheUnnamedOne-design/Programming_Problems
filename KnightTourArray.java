import java.util.*;

public class KnightTourArray {

    // Knight movement directions
    static int[][] dir = {
        { 2, 1 }, { 1, 2 }, { -1, 2 }, { -2, 1 },
        { -2, -1 }, { -1, -2 }, { 1, -2 }, { 2, -1 }
    };

    // Count how many valid options exist from (x, y)
    static int countOptions(int[][] board, int x, int y, int n) {
        int count = 0;
        for (int[] d : dir) {
            int nx = x + d[0];
            int ny = y + d[1];
            if (nx >= 0 && ny >= 0 && nx < n && ny < n && board[nx][ny] == -1) {
                count++;
            }
        }
        return count;
    }

    // Generate moves sorted by Warnsdorff's rule
    static int[][] getSortedMoves(int[][] board, int x, int y, int n) {

        int[][] moves = new int[8][2]; // store {degree, dirIndex}
        int count = 0;

        for (int i = 0; i < 8; i++) {
            int nx = x + dir[i][0];
            int ny = y + dir[i][1];
            if (nx >= 0 && ny >= 0 && nx < n && ny < n && board[nx][ny] == -1) {
                moves[count][0] = countOptions(board, nx, ny, n);
                moves[count][1] = i;
                count++;
            }
        }

        // trim array to actual size
        int[][] valid = new int[count][2];
        for (int i = 0; i < count; i++) valid[i] = moves[i];

        // sort by degree
        Arrays.sort(valid, Comparator.comparingInt(a -> a[0]));

        return valid;
    }

    // Recursive knight tour utility
    static boolean knightTourUtil(int x, int y, int step, int[][] board, int n) {

        if (step == n * n) return true;

        int[][] moves = getSortedMoves(board, x, y, n);

        for (int[] move : moves) {
            int idx = move[1];
            int nx = x + dir[idx][0];
            int ny = y + dir[idx][1];

            board[nx][ny] = step;

            if (knightTourUtil(nx, ny, step + 1, board, n))
                return true;

            board[nx][ny] = -1; // backtrack
        }

        return false;
    }

    // Main knight tour function
    static int[][] knightTour(int n) {

        int[][] board = new int[n][n];

        // initialize board
        for (int i = 0; i < n; i++)
            Arrays.fill(board[i], -1);

        board[0][0] = 0; // start at top-left corner

        if (!knightTourUtil(0, 0, 1, board, n)) {
            // return {{-1}} to signify no solution
            return new int[][] { { -1 } };
        }

        return board;
    }

    // ---------------------- DRIVER CODE -------------------------
    public static void main(String[] args) {

        int[] tests = { 5, 3, 6, 1, 4 };

        for (int n : tests) {
            System.out.println("N = " + n);
            int[][] result = knightTour(n);

            if (result.length == 1 && result[0].length == 1 && result[0][0] == -1) {
                System.out.println("No solution exists.\n");
            } else {
                System.out.println("Solution found:");
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        System.out.printf("%3d ", result[i][j]);
                    }
                    System.out.println();
                }
                System.out.println();
            }
        }
    }
}
