class Solution {
    private void dfs(int[][] grid, boolean[][] visited, int i, int j){
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || visited[i][j] || grid[i][j] == 0) return;

        visited[i][j] = true;

        dfs(grid, visited, i - 1, j);
        dfs(grid, visited, i + 1, j);
        dfs(grid, visited, i, j - 1);
        dfs(grid, visited, i, j + 1);
    }

    public int numEnclaves(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0;i < m;i++){
            dfs(grid, visited, i, 0);
            dfs(grid, visited, i, n - 1);
        }

        for (int i = 0;i < n;i++){
            dfs(grid, visited, 0, i);
            dfs(grid, visited,  m -1, i);
        }

        int count = 0;
        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (!visited[i][j] && grid[i][j] == 1){
                    count++;
                }
            }
        }

        return count;
    }
}