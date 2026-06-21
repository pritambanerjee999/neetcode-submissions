class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        if(nums.length < 3) {
            return new ArrayList<>();
        }

        Arrays.sort(nums);
        Set<List<Integer>> ans = new HashSet<>();
        for(int i = 0; i < nums.length - 2; i++) {
            int start = i + 1;
            int end = nums.length - 1;
            while(start < end) {
                int sum = nums[i] + nums[start] + nums[end];
                if(sum == 0) {
                    List<Integer> list = List.of(nums[i], nums[start], nums[end]);
                    ans.add(list);
                    start++;
                    end--;
                }
                else if(sum < 0) {
                    start++;
                } 
                else {
                    end--;
                }
            }
        }

        return new ArrayList<>(ans);
    }
}
