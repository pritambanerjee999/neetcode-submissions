class Solution {
    public boolean isAnagram(String s, String t) {
        int[] x = new int[26];
        int[] y = new int[26];

        for(char c: s.toCharArray()) {
            x[c - 'a']++;
        }

        for(char c: t.toCharArray()) {
            y[c - 'a']++;
        }

        for(int i = 0; i < 26; i++) {
            if(x[i] != y[i]) {
                return false; 
            }
        }
        
        return true;

    }
}
