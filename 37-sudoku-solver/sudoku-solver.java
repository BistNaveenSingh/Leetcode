class Solution {
    public void solveSudoku(char[][] board) {
        Solve(board);
    }

    public boolean Solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    for (char num = '1'; num <= '9'; num++) {
                        if (isSafe(board, i, j, num)) {
                            board[i][j] = num;
                            if (Solve(board)) {
                                return true;
                            }
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isSafe(char[][] board, int r, int c, char num) {
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == num) {
                return false;
            }
            if (board[i][c] == num) {
                return false;
            }
            int row = 3 * (r / 3) + i / 3;
            int col = 3 * (c / 3) + i % 3;
            if (board[row][col] == num) {
                return false;
            }
        }
        return true;
    }
}