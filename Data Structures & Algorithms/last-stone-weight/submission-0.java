class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> { return b - a;});
        for(int stone : stones) {
            pq.offer(stone);
        }
        while(pq.size() >= 2) {
            int s1 = pq.poll();
            int s2 = pq.poll();
           
            if(s1 != s2) {
                //int s = Math.abs(s1 - s2);
                pq.offer(s1 - s2);
            }
        }

        if(pq.size() == 0) { return 0;}
        else return pq.peek();
    }
}
