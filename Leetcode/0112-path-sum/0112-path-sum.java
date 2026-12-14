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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        
        return ifPathExist(root, 0, targetSum);
    }

    public boolean ifPathExist(TreeNode root, int sum, int target){

        if(root == null) return false;

        sum += root.val;

        if(root.left == null && root.right == null){
            return sum == target;
        }

        return ifPathExist(root.left, sum, target) || ifPathExist(root.right, sum, target);
    }
}