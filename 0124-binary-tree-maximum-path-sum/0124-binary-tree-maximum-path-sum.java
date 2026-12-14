/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private int maxSum;
    public int maxPathSum(TreeNode root) {
        maxSum =Integer.MIN_VALUE;
        findMaxSum(root);

        return maxSum;

    }

    private  int findMaxSum(TreeNode root){

        if (root == null) {
            return 0;
        }
      

        int leftSum = Math.max(0,findMaxSum(root.left));
        int rightSum = Math.max(0,findMaxSum(root.right));

        int withroot = leftSum+rightSum+root.val;

        maxSum=Math.max(maxSum,withroot);

        return root.val +Math.max(leftSum,rightSum);
    }



       
    
}