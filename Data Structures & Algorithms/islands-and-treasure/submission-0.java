class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int[][] rooms = grid;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < rooms.length; i++) {
            for(int j = 0; j < rooms[0].length; j++) {
                if(rooms[i][j] == 0) {
                    q.offer(new int[]{i, j});
                }
            }
        }

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            for(int[] dir : dirs) {
                int r = dir[0] + curr[0];
                int c = dir[1] + curr[1];

                if(r < 0 || r >= rooms.length 
                 || c < 0 || c >= rooms[0].length
                 || rooms[r][c] == -1 || rooms[r][c] != Integer.MAX_VALUE) {
                    continue;     
                } 
                rooms[r][c] = rooms[curr[0]][curr[1]] + 1;
                q.add(new int[]{r, c});
            } 
        }
    }

    private void dfs(int[][] grid, int i, int j, int distance) {
        if(i < 0 || i >= grid.length
           || j < 0 || j >= grid[0].length
           || grid[i][j] != -1) {
            return;
        }
       
        if(grid[i][j] != 0 && grid[i][j] > distance ) {
            grid[i][j] = distance;
        }
        distance++;
        dfs(grid, i - 1, j, distance);
        dfs(grid, i + 1, j, distance);
        dfs(grid, i, j - 1, distance);
        dfs(grid, i, j + 1, distance);
    }
}
