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
    TreeNode prevNode = null;
    public void flatten(TreeNode root) {
        flattenTree(root);
    }

    public void flattenTree(TreeNode root){
        if(root == null) return;

        flattenTree(root.right);
        flattenTree(root.left);
        root.left = null;
        root.right = prevNode;
        prevNode = root;
    }
}