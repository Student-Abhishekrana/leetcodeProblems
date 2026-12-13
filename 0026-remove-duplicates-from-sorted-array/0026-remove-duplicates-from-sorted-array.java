class Solution {
    public int removeDuplicates(int[] nums) {
      int point=1;
      
      for(int i=1; i<nums.length;i++){
        if(nums[i]!=nums[point-1]){
            nums[point]=nums[i];
            point++;
        }
      }
    

       return point;
    }
}