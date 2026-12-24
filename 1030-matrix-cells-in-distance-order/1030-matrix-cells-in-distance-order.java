class Solution {
    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        int[][] result = new int[rows * cols][2];

        boolean[][] visited = new boolean[rows][cols];

        Queue<int[]> bfs = new LinkedList<>();

        bfs.offer(new int[]{rCenter, cCenter});

        int index = 0;
        result[index++] = new int[] {rCenter, cCenter};
        visited[rCenter][cCenter] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while(!bfs.isEmpty()){
            int size = bfs.size();

            for (int i = 0;i < size;i++){
                int[] curr = bfs.poll();

                for (int j = 0;j < 4;j++){
                    int x = curr[0] + dr[j];
                    int y = curr[1] + dc[j];

                    if (x >= 0 && y >= 0 && x < rows && y < cols && !visited[x][y]){
                        bfs.offer(new int[]{x, y});
                        result[index++] = new int[]{x, y};
                        visited[x][y] = true;
                    }
                }
            }
        }

        return result;
    }
}