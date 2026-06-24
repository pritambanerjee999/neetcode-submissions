class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0, nums, target, temp, ans);
        return ans;
    }

    private void backtrack(int start, int[] nums, int rem, 
         List<Integer> temp, List<List<Integer>> ans) {

        if(rem == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(rem < 0) {
            return;
        }

        for(int i = start; i < nums.length; i++) {
            temp.add(nums[i]);
            backtrack(i, nums, rem - nums[i], temp, ans);
            temp.remove(temp.size() - 1);
        }

    }
}
