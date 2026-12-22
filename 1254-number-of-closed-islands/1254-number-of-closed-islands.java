class Solution {
    private boolean dfs(int[][] grid, boolean[][] visited, int i, int j){
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) return false;

        if (visited[i][j] || grid[i][j] == 1) return true;

        visited[i][j] = true;

        boolean first = dfs(grid, visited, i - 1, j);
        boolean second = dfs(grid, visited, i + 1, j);
        boolean third = dfs(grid, visited, i, j - 1);
        boolean fourth = dfs(grid, visited, i, j + 1);

        return first && second && third && fourth;
    }

    public int closedIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        int count = 0;
        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid[i][j] == 0 && !visited[i][j]){
                    if (dfs(grid, visited, i, j)) count++;
                }
            }
        }

        return count;
    }
}