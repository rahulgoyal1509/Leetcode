class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length, n = maze[0].length;

        Queue<int[]> bfs = new LinkedList<>();
        bfs.offer(entrance);
        bfs.offer(null);

        int steps = 0;
        while(!bfs.isEmpty()){
            int[] curr = bfs.poll();

            if (curr == null){
                if (!bfs.isEmpty()){
                    bfs.offer(null);
                    steps++;
                }

                continue;
            }

            int[] dr = {-1, 1, 0, 0};
            int[] dc = {0, 0, -1, 1};

            for (int i = 0;i < 4;i++){
                int x = curr[0] + dr[i];
                int y = curr[1] + dc[i];


                if (x >= 0 && y >= 0 && x < m && y < n && maze[x][y] == '.'){
                    bfs.offer(new int[]{x, y});
                    maze[x][y] = '+';

                    if ((x == 0 || y == 0 || x == m - 1 || y == n - 1) && (x != entrance[0] || y != entrance[1])) return steps + 1;
                }
                
            }
        }

        return -1;
    }
}