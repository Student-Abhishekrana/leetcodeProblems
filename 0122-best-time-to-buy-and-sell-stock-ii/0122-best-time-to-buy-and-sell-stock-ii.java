class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = Integer.MIN_VALUE;

        int buy = prices[0];

        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (i == prices.length - 1) {
                profit += prices[i] - buy;
                buy = prices[i];

            }
            if (prices[i] < prices[i - 1]) {
                profit += prices[i - 1] - buy;
                buy = prices[i];
            }

          

        }
        return profit;
    }
}