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

    public TreeNode mergeTree(TreeNode root){

        if(root.left == null) return root.right;
        if(root.right == null) return root.left;

        TreeNode node = root.left;
        TreeNode leftTree = root.left;
        TreeNode rightTree = root.right;

        while(leftTree.right != null){
            leftTree = leftTree.right;
        }
        leftTree.right = rightTree;
        return node;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        
        if(root == null) return null;

        if(root.val == key){
            return mergeTree(root);
        }

        TreeNode cur = root;
        while(cur != null){
            if(key < cur.val){
                if(cur.left != null && cur.left.val == key){
                    cur.left = mergeTree(cur.left);
                    break;
                }
                cur = cur.left;
            }
            else{
                if(cur.right != null && cur.right.val == key){
                    cur.right = mergeTree(cur.right);
                    break;
                }
                cur = cur.right;
            }
        }
        return root;
    }
}