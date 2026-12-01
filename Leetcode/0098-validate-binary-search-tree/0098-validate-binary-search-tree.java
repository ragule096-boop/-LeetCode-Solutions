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
    public boolean isValidBST(TreeNode root) {
        
        return dfs(Long.MIN_VALUE, Long.MAX_VALUE, root);
    }

    public boolean dfs(long left, long right, TreeNode root){

        if(root == null) return true;

        if(!(left < root.val && root.val < right)) return false;

        return dfs(left, root.val, root.left) && dfs(root.val, right, root.right);
    }
}
