class Solution {
    public List<List<Integer>> permute(int[] nums) {
        if(nums.length == 0) { return new ArrayList<>(); }
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums, temp, ans);
        return ans;
    }

    private void backtrack(int[] nums, List<Integer> temp, 
        List<List<Integer>> ans) {

        if(temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp)); 
            return;        
        }
        
        for(int i = 0; i < nums.length; i++) {
            if(temp.contains(nums[i])) {
                continue;
            }
            temp.add(nums[i]);
            backtrack(nums, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
