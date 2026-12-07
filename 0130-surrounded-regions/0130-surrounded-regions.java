class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;

        //check for top and bottom

        for (int j = 0; j < m; j++) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j, m, n);
            }
            if (board[n - 1][j] == 'O') {
                dfs(board, n - 1, j, m, n);
            }
        }

        //check for left & right

        for (int i = 0; i < n; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0, m, n);
            }
            if (board[i][m-1] == 'O') {
                dfs(board, i, m - 1, m, n);
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }else if(board[i][j]=='#'){
                    board[i][j]='O';
                }
            }
        }
    }

    private void dfs(char[][] board, int i, int j, int m, int n) {
        if (i < 0 || i >= n || j < 0 || j >= m || board[i][j] != 'O') {
            return;
        }
        board[i][j] = '#';
        dfs(board, i + 1, j, m,n);
        dfs(board, i, j + 1, m,n);
        dfs(board, i - 1, j, m,n);
        dfs(board, i, j - 1, m,n);
    }
}