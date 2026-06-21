class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        if(nums == null || nums.length == 0) {
            return new ArrayList<>();
        }
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, temp, ans);
        return ans;
    }

    private void backtrack(int start, int[] nums, List<Integer> temp,
      List<List<Integer>> ans) {
        ans.add(new ArrayList<>(temp));
        for(int i = start; i < nums.length; i++) {
            if(i > start && nums[i - 1] == nums[i]) {
                continue;
            }
            temp.add(nums[i]);
            backtrack(i+1, nums, temp, ans);
            temp.remove(temp.size() - 1);
        }

    }
}
