class Solution {
    Set<Integer> set = new HashSet<>();
    public boolean isHappy(int n) {
        if(!set.add(n)) {
            return false;
        }
        
        if(n == 1) {
            return true;
        }
        int sum = 0;
        while(n > 0) {
            int d = n%10; // 15
            sum = sum + (d*d);
            n /= 10;
        }
        return isHappy(sum);
    }
}
