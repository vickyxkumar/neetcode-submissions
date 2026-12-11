class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int nextPrev = cost[n-1];
        int prev = cost[n-2];

        for(int i = n-3; i >= 0; i--){
            int temp = cost[i] + Math.min(prev, nextPrev);
            nextPrev = prev;
            prev = temp;
        }

        System.out.println(nextPrev);
        System.out.println(prev);

        return Math.min(prev, nextPrev);
    }
}