class Solution {
    public List<String> generateParenthesis(int n) {
        if(n == 0) { return new ArrayList<>(); }
        List<String> ans = new ArrayList<>();
        backtrack("", 0, 0, ans, n);
        return ans;
    }

    private void backtrack(String temp, int open, int close, List<String> ans, int n) {
        if(temp.length() == n*2) {
            ans.add(temp);
            return;
        }

        if(close < open) {
            backtrack(temp + ")", open, close + 1, ans, n);
        }

        if(open < n) {
            backtrack(temp + "(", open + 1, close, ans, n);
        }
    }
}