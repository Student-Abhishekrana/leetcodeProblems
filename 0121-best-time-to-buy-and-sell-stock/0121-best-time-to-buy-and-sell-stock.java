class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = Integer.MIN_VALUE;

        int buy = prices[0];

        for (int i = 0; i < prices.length; i++) {
           
            if (buy > prices[i]) {
                buy = prices[i];
            }
            int profit = prices[i] - buy;
            maxProfit = Math.max(maxProfit, profit);
        }
        return maxProfit;
    }
}