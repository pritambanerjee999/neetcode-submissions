class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Queue<Map.Entry<Integer, Integer>> q = new PriorityQueue<>((a,b) -> {
            return b.getValue() - a.getValue();
        });

        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int num : nums) {
            int freq = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, freq);
        }

        for(Map.Entry<Integer, Integer> e : freqMap.entrySet()) {
            q.offer(e);
        }
      
        int[] ans = new int[k];
        for(int i = 0; i < k; i++) {
            ans[i] = q.poll().getKey();
        }
        return ans;
    }
}
