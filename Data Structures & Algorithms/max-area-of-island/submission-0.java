class Solution {
    public int dfs(int [][]grid, int r, int c, boolean[][] isVisited){
        if(r < 0 || c < 0 || r > grid.length-1 || c > grid[0].length-1 || grid[r][c] == 0 || isVisited[r][c]){
            return 0;
        }
        isVisited[r][c] = true;
        int area = dfs(grid, r+1, c, isVisited) + dfs(grid, r-1, c, isVisited) + dfs(grid, r, c+1, isVisited) + dfs(grid, r, c-1, isVisited) + 1;
        return area; 
    }
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        int m = grid.length, n = grid[0].length;
        boolean [][] isVisited = new boolean[m][n];
        for(int i = 0; i< grid.length; i++){
            for(int j = 0; j< grid[0].length; j++){
                if(!isVisited[i][j]){
                    maxArea = Math.max(maxArea, dfs(grid, i, j, isVisited));
                }
            }
        }

        return maxArea;
    }
}
