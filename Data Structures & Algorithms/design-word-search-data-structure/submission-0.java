class TrieNode {
    Map<Character, TrieNode> map;
    boolean endOfWord;
    TrieNode() {
        map = new HashMap<>();
        endOfWord = false;
    }
}
class WordDictionary {
    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }
    
    public void addWord(String word) {
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(!curr.map.containsKey(c)) {
                curr.map.put(c, new TrieNode());
            }
            curr = curr.map.get(c);
        }
        curr.endOfWord = true;
    }
    
    public boolean search(String word) {
        return search(word, root);
    }

    public boolean search(String word, TrieNode root) {
        // if(word.length() == 0) {
        //     return true;
        // }
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(!curr.map.containsKey(c)) {
                if(c == '.') {
                    String searchWord = word.substring(i+1);
                    Set<Character> set = curr.map.keySet();
                    for(Character ch : set) {
                        //curr = curr.map.get(ch);
                        if(search(searchWord, curr.map.get(ch))) { 
                            return true; 
                        }
                    }
                }
               
                return false;
                
            }
            else {
                curr = curr.map.get(c);
            }
        }
        return curr.endOfWord;
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */