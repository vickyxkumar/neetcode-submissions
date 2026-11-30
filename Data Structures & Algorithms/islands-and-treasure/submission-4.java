class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int m = grid.length, n = grid[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 0){
                    queue.offer(new int[]{i,j});
                }
            }
        }

        int [][] dirs = {{1,0}, {-1, 0}, {0,1}, {0,-1}};

        while(!queue.isEmpty()){
            int [] cell = queue.poll();
            int cr = cell[0], cc = cell[1];
            for(int[] dir : dirs){
                int nr = cr + dir[0];
                int nc = cc + dir[1];

                if(nr < 0 || nc < 0 || nr > m-1 || nc > n-1){
                    continue;
                }

                if(grid[nr][nc] != Integer.MAX_VALUE){
                    continue;
                }

                grid[nr][nc] = grid[cr][cc] + 1;
                queue.add(new int[]{nr, nc});

            }
        }
    }
}
