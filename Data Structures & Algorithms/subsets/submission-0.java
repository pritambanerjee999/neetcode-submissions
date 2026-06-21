class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        int start = 0;
        backtrack(nums, start, temp, ans);
        return ans;
    }

    private void backtrack(int[] nums, int start, List<Integer> temp, List<List<Integer>> ans) {
        ans.add(new ArrayList<>(temp));

        for(int i = start; i < nums.length; i++) {
            temp.add(nums[i]);
            backtrack(nums, i+1, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
