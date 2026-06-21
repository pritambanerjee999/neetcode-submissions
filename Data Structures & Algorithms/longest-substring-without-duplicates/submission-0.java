class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0) { return 0; }
        int start = 0;
        int end = 0;
        Map<Character, Integer> map = new HashMap<>();
        int max = 0;
        while(end < s.length()) {
            char c = s.charAt(end);
            if(map.containsKey(c)) {
                start = Math.max( start,  map.get(c) + 1);
            }
            map.put(c, end);
            max = Math.max(end - start + 1, max);
            end++;
        }

        return max;
    }
}
