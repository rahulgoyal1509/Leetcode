class Solution {
    private void dfs(char[][] board, boolean[][] visited, int i, int j){
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || visited[i][j] || board[i][j] == 'X') return;

        visited[i][j] = true;

        dfs(board, visited, i - 1, j);
        dfs(board, visited, i + 1, j);
        dfs(board, visited, i, j - 1);
        dfs(board, visited, i, j + 1);
    }

    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0;i < m;i++){
            if (board[i][0] == 'O'){
                dfs(board, visited, i, 0);
            }

            if (board[i][n - 1] == 'O'){
                dfs(board, visited, i, n - 1);
            }
        }

        for (int i = 0;i < n;i++){
            if (board[0][i] == 'O'){
                dfs(board, visited, 0, i);
            }

            if (board[m - 1][i] == 'O'){
                dfs(board, visited, m - 1, i);
            }
        }

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (board[i][j] == 'O' && !visited[i][j]){
                    board[i][j] = 'X';
                }
            }
        }
    }
}