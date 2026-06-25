class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int start = 0;
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        subsets(start, nums, temp, ans);
        return ans;
    }

    private void subsets(int start, int[] nums, List<Integer> temp, 
                List<List<Integer>> ans) {

        ans.add(new ArrayList<>(temp));

        for(int i = start; i < nums.length; i++) {
            temp.add(nums[i]);
            subsets(i + 1, nums, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
