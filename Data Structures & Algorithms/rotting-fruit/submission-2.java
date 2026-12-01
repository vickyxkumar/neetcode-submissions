class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int m = grid.length, n = grid[0].length;
        int fruitCnt = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[] {i, j});
                } else if (grid[i][j] == 1) {
                    fruitCnt++;
                }
            }
        }

        if (fruitCnt == 0)
            return 0;

        int ans = Integer.MAX_VALUE;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        boolean isVisited[][] = new boolean[m][n];

        int count = 0, time = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size != 0) {
                int cell[] = queue.poll();
                int row = cell[0], col = cell[1];
                isVisited[row][col] = true;
                for (int[] dir : directions) {
                    int nr = row + dir[0];
                    int nc = col + dir[1];

                    if (nr < 0 || nc < 0 || nr > m - 1 || nc > n - 1 || isVisited[nr][nc]
                        || grid[nr][nc] == 0 || grid[nr][nc] == 2) {
                        continue;
                    }
                    isVisited[nr][nc] = true;
                    count++;
                    queue.offer(new int[] {nr, nc});
                }
                size--;
            }
            time++;
        }

        if (fruitCnt == count) {
            ans = Math.min(ans, time);
        }

        return ans == Integer.MAX_VALUE ? -1 : ans - 1;
    }
}
