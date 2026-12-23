class Solution {
    private boolean dfs(List<List<Integer>> adj, int[] color, int node){
        for (int neighbour : adj.get(node)){
            if (color[neighbour] == -1){
                color[neighbour] = 1 - color[node];
                if (!dfs(adj, color, neighbour)){
                    return false;
                }
            }
            else if (color[neighbour] != -1 && color[node] == color[neighbour]){
                return false;
            }
        }

        return true;
    }

    public boolean possibleBipartition(int n, int[][] dislikes) {
        int len = dislikes.length;
        int[] color = new int[n + 1];
        Arrays.fill(color, -1);

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0;i <= n;i++){
            adj.add(new ArrayList<>());
        }

        for (int i = 0;i < len;i++){
            int u = dislikes[i][0];
            int v = dislikes[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for (int i = 1;i <= n;i++){
            if (color[i] == -1){
                color[i] = 0;

                if (!dfs(adj, color, i)){
                    return false;
                }
            }
        }

        return true;
    }
}