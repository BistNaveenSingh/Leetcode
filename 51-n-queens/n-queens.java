class Solution {
    List<List<String>> res = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++){
            Arrays.fill(board[i],'.');
        }
        BackTrack(0,board);

        return res;
    }

    public void BackTrack(int row , char[][] board){
        if(row == board.length){
            res.add(Construct(board));
            return ;
        }
        for(int col = 0; col<board.length;col++){
            if(isSafe(board, row,col)){
                board[row][col] = 'Q';
                BackTrack(row+1,board);
                board[row][col] = '.';
            }
        }

    }

    public boolean isSafe(char[][] board, int row, int col){
        int n = board.length;
        for(int i = 0 ;i < n;i++){
            if(board[i][col] == 'Q'){
                return false;
            }
            
        }

        for(int i = row -1 , j = col - 1; i >= 0 && j >= 0; i--,j--){
            if(board[i][j] =='Q'){
                return false;
            }
        }

        for(int i = row-1 ,j = col +1 ; i >=0 && j < board.length;i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
    
    public List<String> Construct(char[][] board){
        List<String> temp = new ArrayList<>();
        for(char[]row:board){
            temp.add(new String(row));
        }

        return temp;
    }
}