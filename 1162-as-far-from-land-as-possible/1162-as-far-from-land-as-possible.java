class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;

        Queue<int[]> q = new LinkedList<>();

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) q.offer(new int[]{i, j});
            }
        }

        if (q.isEmpty() || q.size() == n * n) return -1;

        int dist = -1;
        while (!q.isEmpty()) {
            int size = q.size();

            for (int s = 0; s < size; s++) {
                int[] curr = q.poll();
                for (int k = 0; k < 4; k++) {
                    int x = curr[0] + dr[k];
                    int y = curr[1] + dc[k];

                    if (x >= 0 && y >= 0 && x < n && y < n && grid[x][y] == 0){
                        grid[x][y] = 1;
                        q.offer(new int[]{x, y});
                    }
                }
            }

            dist++;
        }

        return dist;
    }
}
