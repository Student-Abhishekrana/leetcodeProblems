class Solution {
    public int rob(int[] nums) {
        /// using memoization
        int n = nums.length - 1;
        int ans[] = new int[n + 1];

        Arrays.fill(ans, -1);
        ans[n] = recursion(nums, ans, n);
        return ans[n];
    }

    private int recursion(int[] nums, int[] ans, int n) {
        if (n == 0) {
            return nums[0];
        }
        if (n < 0) {
            return 0;
        }

        if (ans[n] != -1) {
            return ans[n];
        }
        ans[n] = Math.max(recursion(nums, ans, n - 1), nums[n] + recursion(nums, ans, n - 2));
        return ans[n];
    }
}