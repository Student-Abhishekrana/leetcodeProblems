class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        if (Math.abs(total) % 2 != 0) {
            return false;
        }

        int subsetsum = total / 2;

        boolean[] dp = new boolean[subsetsum + 1];

        dp[0] = true;

        for (int num : nums) {
            for (int j = subsetsum; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[subsetsum];

    }
}