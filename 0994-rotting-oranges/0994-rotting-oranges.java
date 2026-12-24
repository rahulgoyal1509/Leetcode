class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        Queue<List<Integer>> q = new LinkedList<>();

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid[i][j] == 2){
                    q.offer(new ArrayList<>(List.of(i, j)));
                }
            }
        }

        q.offer(null);

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        int numOfMinutes = 0;
        while(!q.isEmpty()){
            List<Integer> curr = q.poll();

            if (curr == null){
                if (!q.isEmpty()){
                    q.offer(null);
                    numOfMinutes++;
                }

                continue;
            }

            int x = curr.get(0);
            int y = curr.get(1);

            for (int i = 0;i < 4;i++){
                int newX = x + directions[i][0];
                int newY = y + directions[i][1];

                if (newX >= 0 && newY >= 0 && newX < m && newY < n && grid[newX][newY] == 1){
                    q.offer(new ArrayList<>(List.of(newX, newY)));
                    grid[newX][newY] = 2;
                }
            }
        }

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid[i][j] == 1) return -1;
            }
        }

        return numOfMinutes;
    }
}