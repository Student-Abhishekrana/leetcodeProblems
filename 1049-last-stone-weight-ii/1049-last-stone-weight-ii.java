class Solution {
    public int lastStoneWeightII(int[] stones) {

        int sum = 0;
        for (int num : stones) {
            sum += num;
        }
        int target = sum / 2;

        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        int maxReach = 0;
        for (int stone : stones) {
            maxReach = Math.min(target, maxReach + stone);

            for (int i = maxReach; i >= stone; i--) {

                if (dp[i - stone]) {
                    dp[i] = true;
                }

            }

            if (dp[target]) {
                return sum - 2 * target;
            }
        }

        for (int i = target; i >= 0; i--) {
            if (dp[i]) {
                return sum - 2 * i;
            }
        }

        return 0;

    }
}