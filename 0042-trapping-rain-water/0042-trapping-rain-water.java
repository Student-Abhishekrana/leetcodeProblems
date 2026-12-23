class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftmax[] = new int[n];
        int rightmax[] = new int[n];

        //left max
        leftmax[0] = height[0];

        for (int i = 1; i < n; i++) {
            leftmax[i] = Math.max(leftmax[i - 1], height[i]);
        }

        //rightmax
        rightmax[n - 1] = height[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            rightmax[i] = Math.max(rightmax[i + 1], height[i]);

        }

        int trapping_rain_water = 0;

        for (int i = 0; i < n; i++) {
            
            if (leftmax[i] < rightmax[i]) {
                trapping_rain_water += leftmax[i] - height[i];
            } else {
                trapping_rain_water += rightmax[i] - height[i];
            }
        }
        return trapping_rain_water;
    }
}