class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int total_product = 1;
        for (int num = 0; num < nums.length; num++) {
            result[num] = total_product;
            total_product *= nums[num];
        }

        total_product = 1;

        for (int num = nums.length - 1; num >= 0; num--) {
            result[num] *= total_product;
            total_product *= nums[num];
        }

        return result;
    }
}