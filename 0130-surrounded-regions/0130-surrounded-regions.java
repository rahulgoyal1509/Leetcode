class Solution {
    private void change(char[][] board, boolean[][] visited2, int i, int j){
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || visited2[i][j] || board[i][j] == 'X') return;

        visited2[i][j] = true;
        board[i][j] = 'X';

        change(board, visited2, i - 1, j);
        change(board, visited2, i + 1, j);
        change(board, visited2, i, j - 1);
        change(board, visited2, i, j + 1);
    }

    private boolean dfs(char[][] copy, boolean[][] visited, int i, int j){
        if (i < 0 || j < 0 || i >= copy.length || j >= copy[0].length) return false;

        if (visited[i][j] || copy[i][j] == 'X') return true;

        visited[i][j] = true;

        boolean first = dfs(copy, visited, i - 1, j);
        boolean second = dfs(copy, visited, i + 1, j);
        boolean third = dfs(copy, visited, i, j - 1);
        boolean fourth = dfs(copy, visited, i, j + 1);

        return first && second && third && fourth;
    }

    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        boolean[][] visited2 = new boolean[m][n];

        char[][] copy = new char[board.length][];

        for (int i = 0; i < board.length; i++) {
            copy[i] = Arrays.copyOf(board[i], board[i].length);
        }

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (copy[i][j] == 'X' || visited[i][j]) continue;

                if (dfs(copy, visited, i, j)){
                    change(board, visited2, i, j);
                }
            }
        }
    }
}