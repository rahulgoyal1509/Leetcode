class Solution {
    private void dfs(List<List<Integer>> adj, boolean[] visited, int u, int ancestor, List<List<Integer>> result) {
        visited[u] = true;

        result.get(u).add(ancestor);
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(adj, visited, v, ancestor, result);
            }
        }
    }

    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        List<List<Integer>> result = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
        }

        for (int i = 0; i < n; i++) {
            result.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];

            for (int v : adj.get(i)) {
                if (!visited[v]) {
                    dfs(adj, visited, v, i, result);
                }
            }
        }

        return result;
    }
}