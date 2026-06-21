class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] forward = new int[nums.length];
        int[] backward = new int[nums.length];
        forward[0] = 1;
        backward[nums.length - 1] = 1;
        for(int i = 1; i < nums.length; i++) {
            forward[i] = forward[i - 1] * nums[i - 1];
        } 
        for(int i = nums.length - 2; i >= 0; i--) {
            backward[i] = backward[i + 1] * nums[i + 1];
        } 

        int[] ans = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
            ans[i] = forward[i] * backward[i];
        } 
        return ans;
    }


    // 1  2  4   6
    // 1   1   2 8 
    // 48  24  6 1
}   // 48  24 12 8
