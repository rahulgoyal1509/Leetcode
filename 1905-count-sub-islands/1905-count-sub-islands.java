class Solution {
    private boolean dfs(int[][] grid1, int[][] grid2, int i, int j){
        if (i < 0 || j < 0 || i >= grid1.length || j >= grid1[0].length || grid2[i][j] == 0) return true;

        if (grid2[i][j] == 1 && grid1[i][j] == 0) return false;

        grid2[i][j] = 0;

        boolean up = dfs(grid1, grid2, i - 1, j);
        boolean down = dfs(grid1, grid2, i + 1, j);
        boolean left = dfs(grid1, grid2, i, j - 1);
        boolean right = dfs(grid1, grid2, i, j + 1);

        return up && down && left && right;
    }

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int m = grid1.length, n = grid1[0].length;
        
        int islands = 0;
        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid1[i][j] == 1 && grid2[i][j] == 1){
                    if (dfs(grid1, grid2, i, j)) islands++;
                }
            }
        }

        return islands;
    }
}