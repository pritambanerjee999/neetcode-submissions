class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(Character c: s.toCharArray()) {
           if(c == ')' || c == '}' || c == ']') {
               if(stack.isEmpty()) {
                   return false;
               } 
               char curr = stack.pop();
               if(c == ')' && curr != '(') {
                   return false;
               }
               else if(c == '}' && curr != '{') {
                   return false;
               }
               else if(c == ']' && curr != '[') {
                   return false;
               }
           }
           else {
               stack.push(c);
           } 
           
        }
        if(!stack.isEmpty()) {
            return false;
        }
        return true;
    }
}
