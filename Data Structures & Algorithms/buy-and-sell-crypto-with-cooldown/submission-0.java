class Solution {

    public int dfs(int [] prices, int idx, int canBuy, int dp[][]){
        if(idx >= prices.length) return 0;

        if(dp[idx][canBuy] != 0) return dp[idx][canBuy];

        int skip = dfs(prices, idx + 1, canBuy, dp);
        if(canBuy == 1){
            int buy = dfs(prices, idx + 1, 0, dp) - prices[idx];
            dp[idx][canBuy] = Math.max(buy, skip);
        }else{
            int sell = dfs(prices, idx + 2, 1, dp) + prices[idx];
            dp[idx][canBuy] = Math.max(sell, skip);
        }

        return dp[idx][canBuy];
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int[][] dp = new int[n][2];



        int ans = dfs(prices, 0, 1, dp);

        return ans;

    }
}
