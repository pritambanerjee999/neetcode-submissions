class TrieNode {
    Map<Character, TrieNode> map;
    boolean endOfWord;
    TrieNode() {
        map = new HashMap<>();
        endOfWord = false;
    }
}
class PrefixTree {
    
    TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
        if(word == null || word.length() == 0) {
            return;
        }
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
        if(word == null || word.length() == 0) {
            return true;
        }
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(!curr.map.containsKey(c)) {
                return false;
            }
            curr = curr.map.get(c);
        }
        return curr.endOfWord;

    }

    public boolean startsWith(String prefix) {
        if(prefix == null || prefix.length() == 0) {
            return true;
        }
        TrieNode curr = root;
        for(int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            if(!curr.map.containsKey(c)) {
                return false;
            }
            curr = curr.map.get(c);
        }
        return true;

    }
}
