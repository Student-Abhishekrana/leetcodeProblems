class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            if (nums[left] > nums[right]) {
                right--;
            } else if (nums[left] < nums[right]) {
                left++;
            }
            else if(nums[left]==nums[right]){
                left++;
            }
        }
        return left-1;

    }
}