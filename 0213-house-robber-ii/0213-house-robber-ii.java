class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return nums[0];
        }

        return Math.max(robber(0, n - 2, nums), robber(1, n - 1, nums));
    }

    private int robber(int start, int end, int[] nums) {
        int length = end - start + 1;
        if(length==0){
            return 0;
        }

        if (length == 1) {
            return nums[start];
        }

        
        int[] dp = new int[length];

        dp[0] = nums[start];
        dp[1] = Math.max(nums[start], nums[start + 1]);

        for (int i = 2; i < length; i++) {
            if (nums[i+start] + dp[i - 2] > dp[i - 1]) {
                dp[i] = nums[i+start] + dp[i - 2];
            } else {
                dp[i] = dp[i - 1];
            }
        }
        return dp[length - 1];
    }
}