package own;

public class own {
	public class KnightsTour {

	    static final int N = 8;

	    static int[][] board = new int[N][N];

	    static int[] moveX = {2, 1, -1, -2, -2, -1, 1, 2};
	    static int[] moveY = {1, 2, 2, 1, -1, -2, -2, -1};

	    static boolean isSafe(int x, int y) {
	        return x >= 0 && y >= 0 &&
	               x < N && y < N &&
	               board[x][y] == -1;
	    }

	    static boolean solve(int x, int y, int move) {

	        if (move == N * N)
	            return true;

	        for (int k = 0; k < 8; k++) {

	            int nextX = x + moveX[k];
	            int nextY = y + moveY[k];

	            if (isSafe(nextX, nextY)) {

	                board[nextX][nextY] = move;

	                if (solve(nextX, nextY, move + 1))
	                    return true;

	                board[nextX][nextY] = -1;
	            }
	        }

	        return false;
	    }

	    static void printBoard() {

	        for (int i = 0; i < N; i++) {

	            for (int j = 0; j < N; j++) {
	                System.out.printf("%2d ", board[i][j]);
	            }

	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {

	        for (int i = 0; i < N; i++)
	            for (int j = 0; j < N; j++)
	                board[i][j] = -1;

	        board[0][0] = 0;

	        System.out.println("Solving Knight's Tour...");

	        if (solve(0, 0, 1)) {
	            System.out.println("Solution Found!");
	            printBoard();
	        } else {
	            System.out.println("No Solution Found!");
	        }
	    }
	}

}
