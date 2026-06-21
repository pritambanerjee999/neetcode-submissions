class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return a[0] - b[0];
        });
        for(int[] interval : intervals) {
            pq.offer(interval);
        }

        pq.offer(newInterval);

        List<int[]> ans = new ArrayList<>();
        ans.add(pq.poll());
        while(!pq.isEmpty()) {
            int[] prev = ans.get(ans.size() - 1);
            int[] curr = pq.poll();

            if(prev[1] < curr[0]) {
                ans.add(curr);
            }
            else {
                int[] combined = new int[2];
                combined[0] = Math.min(prev[0], curr[0]);
                combined[1] = Math.max(prev[1], curr[1]);
                ans.remove(ans.size() - 1);
                ans.add(combined);
            }
        }
       
        int[][] ansArr = new int[ans.size()][2];
        for(int i = 0; i < ans.size(); i++) {
            ansArr[i] = ans.get(i);
        }
        return ansArr;
    }
}
