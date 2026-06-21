class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0) { return new ArrayList<>(); }
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs) {
            String key = getStringKey(str);
            List<String> list = map.getOrDefault(key, 
                     new ArrayList<>());
            list.add(str);
            map.put(key, list);
        }
       // System.out.println(map);
        return new ArrayList<>(map.values());
    }

    private String getStringKey(String str) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        } 

        StringBuilder sb = new StringBuilder();
        for(Map.Entry entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(entry.getValue());
        }
      //  System.out.println(sb.toString());
        return sb.toString();
    }
}
