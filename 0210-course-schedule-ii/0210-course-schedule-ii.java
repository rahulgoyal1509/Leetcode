class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Queue<Integer> q = new LinkedList<>();
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegre = new int[numCourses];

        for (int i = 0;i < numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for (int[] row : prerequisites){
            adj.get(row[1]).add(row[0]);

            indegre[row[0]]++;
        }

        int[] result = new int[numCourses];

        int index = 0;
        boolean isEmpty = true;

        for (int i = 0;i < numCourses;i++){
            if (indegre[i] == 0){
                q.offer(i);
                result[index++] = i;
                isEmpty = false;
            }
        }

        int count = 0;
        while (!q.isEmpty()){
            int curr = q.poll();
            count++;

            for (int neighbour : adj.get(curr)){
                indegre[neighbour]--;

                if (indegre[neighbour] == 0){
                    q.offer(neighbour);
                    result[index++] = neighbour;
                    isEmpty = false;
                }
            }
        }

        if (isEmpty || count != numCourses) return new int[]{};

        return result;
    }
}