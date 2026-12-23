class Solution {
    private boolean dfs(int[][] graph, boolean[] visited, int node, Set<Integer> setA, Set<Integer> setB, boolean flag){
        visited[node] = true;
        if (flag){
            setA.add(node);
        }
        else{
            setB.add(node);
        }

        for (int neighbour : graph[node]){
            boolean containsA = setA.contains(node) && setA.contains(neighbour);
            boolean containsB = setB.contains(node) && setB.contains(neighbour);

            if (visited[neighbour] && (containsA || containsB)){
                return false;
            }
            else if (!visited[neighbour]){
                if (!dfs(graph, visited, neighbour, setA, setB, !flag)){
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isBipartite(int[][] graph) {
        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();

        boolean[] visited = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                if (!dfs(graph, visited, i, setA, setB, true)) {
                    return false;
                }
            }
        }

        return true;
    }
}