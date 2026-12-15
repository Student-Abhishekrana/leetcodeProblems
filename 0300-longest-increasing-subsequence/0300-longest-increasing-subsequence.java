class Solution {
    public int lengthOfLIS(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);

        }

        int[] arr = new int[set.size()];
        int i = 0;
        for (int num : set) {
            arr[i++] = num;
        }
        Arrays.sort(arr);

   

        return lcs(nums, arr);
    }

    private int lcs(int[]num1, int[]num2){
        int n=num1.length;
        int m =num2.length;

        if(m>n){
            return lcs(num2,num1);
        }

        int result[][] =new int[n+1][m+1];

       

        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(num1[i-1]==num2[j-1]){
                    result[i][j]=1+result[i-1][j-1];
                }else{

                int ans1 =result[i-1][j];
                int ans2 =result[i][j-1];
                result[i][j]=Math.max(ans1,ans2);
                }
            }
        }
        return result[n][m];

    }
}