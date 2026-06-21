class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if(numCourses == 0) { return new int[0]; }
        
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int[] inDegree = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
            inDegree[i] = 0;
        }

        for(int[] prerequisite : prerequisites) {
            int from = prerequisite[1];
            int to = prerequisite[0];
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

        List<Integer> list = new ArrayList<>();

        while(!q.isEmpty()) {
            int curr = q.poll();
            list.add(curr);
            List<Integer> neighbours = graph.get(curr);
            for(int n : neighbours) {
                inDegree[n]--;
                if(inDegree[n]==0) {
                    q.offer(n);
                }
            }
        }

        if(list.size() == numCourses) {
            int[] ans = new int[numCourses];
            for(int i =0; i < numCourses; i++) {
                ans[i] = list.get(i);
            }
            return ans;
        }
        else {
            return new int[0];
        }
    }
}