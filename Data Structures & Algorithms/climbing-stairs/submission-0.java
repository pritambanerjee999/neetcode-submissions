class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    public int climbStairs(int n) {
       // if(n == 0) { return 0;}
        if(n <= 1) { 
            map.put(n, 1); 
            return 1;
        }
        if(n == 2) { 
            map.put(n, 2); 
            return 2;
        }
        if(map.containsKey(n)) { return map.get(n); }
        int k = climbStairs(n - 1) + climbStairs(n - 2);
        map.put(n, k);
        return k;
    }
}


// 1 -> 1
// 2 -> 2
// 3 -> 3
// 4 -> 1 + 1 + 1 + 1
//      1 + 1 + 2
//      1 + 3
//      2 + 1 + 1
//      2 + 2
//      3 + 1

// 1 + 1 + 2 + 3 + 5 

     
