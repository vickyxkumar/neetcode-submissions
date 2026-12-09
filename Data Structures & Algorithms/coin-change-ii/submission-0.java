class Solution {
    public int change(int amount, int[] coins) {
        // sort the coin array
        Arrays.sort(coins);
        int n = coins.length;

        int[][] dp = new int[n+1][amount+1];
        for(int i = 1; i <= n; i++){
            dp[i][0] = 1;
        }

        for(int coinIdx = 1; coinIdx <= n; coinIdx++){
            int coin = coins[coinIdx-1];
            for(int amt = 1; amt <= amount; amt++){
                int notInclude = dp[coinIdx-1][amt];
                int include = amt < coin ? 0 : dp[coinIdx][amt - coin];

                dp[coinIdx][amt] = notInclude + include;
            }
        }

        return dp[n][amount];
    }
}
