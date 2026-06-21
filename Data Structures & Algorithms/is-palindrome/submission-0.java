class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;

        while(start <= end) {
            if(!Character.isLetterOrDigit(s.charAt(start))) {
                start++;
            }
            else if(!Character.isLetterOrDigit(s.charAt(end))) {
                end--;
            }
            else {
                char c1 = s.charAt(start);
                char c2 = s.charAt(end);
                if(Character.isLetter(c1) && Character.isLetter(c2)) {
                    c1 = Character.toLowerCase(c1);
                    c2 = Character.toLowerCase(c2);
                    if(c1 != c2) {
                        return false;
                    }
                }
                else if(c1 != c2) {
                    return false;
                }
              
                start++;
                end--;
                
            }
        }

        return true;
    }
}
