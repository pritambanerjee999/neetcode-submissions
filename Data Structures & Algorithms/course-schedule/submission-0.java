class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for(int i = 0; i < numCourses; i++) {
            inDegree[i] = 0;
            graph.put(i, new ArrayList<>());
        }

        for(int[] prerequisite : prerequisites) {
            int to = prerequisite[0];
            int from = prerequisite[1];
            List<Integer> neighbours = graph.get(from);
            neighbours.add(to);
            graph.put(from, neighbours);
            inDegree[to]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++) {
            if(inDegree[i] == 0) {
                q.offer(i);
            }
        }

        int completed = 0;
        while(!q.isEmpty()) {
            int curr = q.poll();
            List<Integer> neighbours = graph.get(curr);
            completed++;
            for(int neighbour : neighbours) {
                inDegree[neighbour]--;
                if(inDegree[neighbour] == 0) {
                    q.offer(neighbour);
                }
            }
        }

        return completed == numCourses; 

    }
}
