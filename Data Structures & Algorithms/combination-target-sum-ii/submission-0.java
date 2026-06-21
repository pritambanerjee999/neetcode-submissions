class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        if(candidates == null || candidates.length == 0) {
            return new ArrayList<>();
        }
        Arrays.sort(candidates);
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0, candidates, target, temp, ans);
        return ans;
    }

    private void backtrack(int start, int[] candidates, int rem, 
        List<Integer>temp, List<List<Integer>> ans) {
        
        if(rem == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

         if(rem < 0) {
            return;
         }

        for(int i = start; i < candidates.length; i++) {
            if(i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }
            temp.add(candidates[i]);
            backtrack(i + 1, candidates, rem - candidates[i], temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
