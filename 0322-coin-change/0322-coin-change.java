class Solution {
    public int coinChange(int[] coins, int amount) {

        int n = coins.length;

        int[] dp = new int[amount + 1];

        for (int j = 0; j < amount + 1; j++) {
            dp[j] = amount + 1;
        }

        dp[0] = 0;

        for (int j = 1; j < amount + 1; j++) {
            for (int i = 1; i < n + 1; i++) {

                int coin = coins[i - 1];

                if (j >= coin) {
                    dp[j] = Math.min(dp[j - coin] + 1, dp[j]);
                }
            }
        }

        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}