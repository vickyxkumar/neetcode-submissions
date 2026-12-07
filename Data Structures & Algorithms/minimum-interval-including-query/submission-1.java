class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // the steps are:
        // 1. sort the intervals and queries
        // 2. run a loop until you not reach to the end of queries
        // 3. Decide whether it needs to add in min heap or or popping from the heap

        int n = queries.length, m = intervals.length;
        int[][] bookmark = new int[n][2];

        for (int i = 0; i < n; i++) {
            bookmark[i][0] = queries[i];
            bookmark[i][1] = i;
        }

        Arrays.sort(bookmark, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[0] == b[0]){
                return Integer.compare(a[1], b[1]);
            }


            return Integer.compare(a[0], b[0]);
        });

        int i = 0, j = 0;
        int ans[] = new int[n];
        Arrays.fill(ans, -1);
        while (i < n) {
            int[] query = bookmark[i];
            int queryVal = query[0];
            int queryPosition = query[1];

            while (j < m && intervals[j][0] <= queryVal) {
                pq.offer(new int[] {intervals[j][1] - intervals[j][0] + 1, intervals[j][1]});
                j++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < queryVal) {
                pq.poll();
            }

            ans[queryPosition] = pq.isEmpty() ? -1 : pq.peek()[0];
            i++;
        }

        return ans;
    }
}
