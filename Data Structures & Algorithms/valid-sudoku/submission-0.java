class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = 9;
        HashSet[] rowSet = new HashSet[n];
        HashSet[] colSet = new HashSet[n];
        HashSet[] boxSet = new HashSet[n];

        for(int i = 0; i < n; i++) {
            rowSet[i] = new HashSet();
            colSet[i] = new HashSet();
            boxSet[i] = new HashSet();
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                Character c = board[i][j]; 
                if  (c == '.') continue; 
                if(!rowSet[i].add(c)) { 
                    return false; 
                }

                if(!colSet[j].add(c)) { 
                    return false; 
                }

                int boxSetNum = (i/3)*3 + j/3;
              //  System.out.println("c = " + c + ", boxSetNum = " + boxSetNum);
                if(!boxSet[boxSetNum].add(c)) {
                    return false;
                }

            }
        }

        return true;

    }
}
