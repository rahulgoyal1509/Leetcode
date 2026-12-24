class Solution {
    public int shortestBridge(int[][] grid) {
        int n = grid.length;

        Queue<int[]> q = new LinkedList<>();
        Queue<int[]> bfs = new LinkedList<>();

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        boolean[][] visited = new boolean[n][n];

        for (int i = 0;i < n;i++){
            boolean flag = false;

            for (int j = 0;j < n;j++){
                if (grid[i][j] == 1){
                    q.offer(new int[]{i, j});
                    bfs.offer(new int[]{i, j});
                    visited[i][j] = true;

                    while(!q.isEmpty()){
                        int[] curr = q.poll();
                        
                        for (int k = 0;k < 4;k++){
                            int x = curr[0] + dr[k];
                            int y = curr[1] + dc[k];

                            if (x >= 0 && y >= 0 && x < n && y < n && grid[x][y] == 1 && !visited[x][y]){
                                q.offer(new int[]{x, y});
                                bfs.offer(new int[]{x, y});
                                visited[x][y] = true;
                            }
                        }
                    }

                    flag = true;
                    break;
                }
            }

            if (flag) break;
        }

        bfs.offer(null);

        int flips = 0;
        while(!bfs.isEmpty()){
            int[] curr = bfs.poll();

            if (curr == null){
                if (!bfs.isEmpty()){
                    bfs.offer(null);
                    flips++;
                }

                continue;
            }

            for (int i = 0;i < 4;i++){
                int x = curr[0] + dr[i];
                int y = curr[1] + dc[i];

                if (x >= 0 && y >= 0 && x < n && y < n){
                    if (grid[x][y] == 0){
                        if (!visited[x][y]){
                            bfs.offer(new int[]{x, y});
                            visited[x][y] = true;
                        }
                    }
                    else{
                        if (!visited[x][y]){
                            return flips;
                        }
                    }
                }
            }
        }

        return 0;
    }
}