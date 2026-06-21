class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                if(grid[i][j] == 1) {
                    int area = dfs(grid, i, j) ;
                    max = Math.max(area, max);
                }
            }
        }

        return max;
    }

    private int dfs(int[][] grid, int i, int j) {
        if(i < 0 || i >= grid.length 
        || j < 0 || j >= grid[0].length 
        || grid[i][j] == 0) {
            return 0;
        }
        grid[i][j] = 0;

        int area = dfs(grid, i + 1, j) 
                  + dfs(grid, i - 1, j)
                  + dfs(grid, i, j + 1)
                  + dfs(grid, i, j - 1) 
                  + 1;
        return area;
    }
}
