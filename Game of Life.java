class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        int[][] copy = new int[m][n];

        // Copy original board
        for(int i = 0; i < m; i++) {
            copy[i] = board[i].clone();
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                int sum =
                    (i > 0 ? copy[i-1][j] : 0) +
                    (i < m-1 ? copy[i+1][j] : 0) +
                    (j > 0 ? copy[i][j-1] : 0) +
                    (j < n-1 ? copy[i][j+1] : 0) +
                    (i > 0 && j > 0 ? copy[i-1][j-1] : 0) +
                    (i > 0 && j < n-1 ? copy[i-1][j+1] : 0) +
                    (i < m-1 && j > 0 ? copy[i+1][j-1] : 0) +
                    (i < m-1 && j < n-1 ? copy[i+1][j+1] : 0);

                if(copy[i][j] == 0) {
                    if(sum == 3) 
                        board[i][j] = 1;
                }
                else {
                    if(sum < 2 || sum > 3) 
                        board[i][j] = 0;
                }
            }
        }
    }
}