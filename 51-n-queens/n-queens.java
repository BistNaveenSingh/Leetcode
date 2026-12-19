class Solution {
    List<List<String>> res = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i =0; i < n;i++){
            Arrays.fill(board[i], '.');
        }

        backtrack(0,board);

        return res;
    }

    public void backtrack(int row, char[][] board){
        if(board.length == row){
            res.add(construct(board));
            return;
        }


        for(int col =0;col < board.length ; col++){
            if(isSafe(board,row,col)){
                board[row][col] ='Q';
                backtrack(row+1,board);
                board[row][col] ='.';
            }
        }
    }

    public boolean isSafe(char[][] board, int row , int col){
        int n = board.length;
        for(int i =0; i<n ; i++){
            if(board[i][col] =='Q'){
                return false;
            }
        }
        for(int i = row - 1, j = col-1 ; i >= 0 && j >= 0; i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        for(int i = row - 1, j = col+1; i >= 0 && j < n; i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }


    public List<String> construct(char[][] ans){
        List<String> temp = new ArrayList<>();
        for(char[] ch : ans){
            temp.add(new String(ch));
        }

        return temp;
    }
}