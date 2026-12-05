package myown;

public class chess {
	public class NQueens {

	    static int N = 8;
	    static int solutions = 0;

	    static boolean isSafe(int[][] board, int row, int col) {

	        for (int i = 0; i < col; i++)
	            if (board[row][i] == 1)
	                return false;

	        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
	            if (board[i][j] == 1)
	                return false;

	        for (int i = row, j = col; i < N && j >= 0; i++, j--)
	            if (board[i][j] == 1)
	                return false;

	        return true;
	    }

	    static void solve(int[][] board, int col) {

	        if (col == N) {
	            solutions++;
	            printBoard(board);
	            return;
	        }

	        for (int row = 0; row < N; row++) {

	            if (isSafe(board, row, col)) {

	                board[row][col] = 1;

	                solve(board, col + 1);

	                board[row][col] = 0;
	            }
	        }
	    }

	    static void printBoard(int[][] board) {

	        System.out.println("Solution " + solutions);

	        for (int[] row : board) {
	            for (int cell : row)
	                System.out.print(cell == 1 ? " Q " : " . ");

	            System.out.println();
	        }

	        System.out.println();
	    }

	    public static void main(String[] args) {

	        int[][] board = new int[N][N];

	        solve(board, 0);

	        System.out.println("Total Solutions: " + solutions);
	    }
	}

}
