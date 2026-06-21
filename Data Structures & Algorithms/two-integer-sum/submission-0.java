class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(nums.length < 2) { return new int[]{-1, -1}; }
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int rem = target - nums[i];

            if(map.containsKey(rem)) {
                int x = map.get(rem);
                return new int[]{x, i};
            }
            else {
                map.put(nums[i], i);
            }
        }

        return new int[]{-1, -1};
    }
}
