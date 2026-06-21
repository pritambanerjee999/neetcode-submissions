class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        int start = 0;
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums, start, target, temp, ans);
        return ans;
    }

    private void backtrack(int[] nums, int start, int rem, List<Integer> temp, 
            List<List<Integer>> ans) {
        
        if(rem == 0) {
            ans.add(new ArrayList<>(temp));
        }
        if(rem < 0) { return; }

        for(int i = start; i < nums.length; i++) {
            temp.add(nums[i]);
            backtrack(nums, i , rem - nums[i], temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
