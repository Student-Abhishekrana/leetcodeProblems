class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        //recursion
        return helper(nums, target, 0, 0);

    }

    private int helper(int[] nums, int target, int index, int sum) {
        if (index >= nums.length) {
            return target == sum ? 1 : 0;
        }

        int plus = helper(nums, target, index + 1, sum + nums[index]);
        int minus = helper(nums, target, index + 1, sum - nums[index]);
        return plus + minus;
    }
}