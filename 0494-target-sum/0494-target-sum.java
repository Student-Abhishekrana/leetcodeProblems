class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        //recursion
        int n = nums.length;

        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if(Math.abs(target)>sum || (sum+target)%2==1){
            return 0;
        }
        int subsetSum = (target + sum) / 2;

        int dp[] = new int[subsetSum + 1];
        dp[0] =1;
        for (int num : nums) {
            for (int j = subsetSum; j >= num; j--) {
                dp[j] += dp[j - num];
            }
        }
        return dp[subsetSum];

    }
}