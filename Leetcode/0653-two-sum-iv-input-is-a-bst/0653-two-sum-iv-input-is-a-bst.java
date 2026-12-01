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

 class BSTIterator{

    Stack<TreeNode> stack;
    boolean reverse;

    public BSTIterator(TreeNode node, boolean reverse){
        this.reverse = reverse;
        stack = new Stack<>();
        pushAll(node);
    }

    public void pushAll(TreeNode node){
        while(node != null){
            stack.push(node);
            if(reverse){
                node = node.right;
            }
            else{
                node = node.left;
            }
        }
    }

    public int next(){
        TreeNode node = stack.pop();
        if(reverse){
            pushAll(node.left);
        }
        else{
            pushAll(node.right);
        }
        return node.val;
    }
 }


class Solution {
    public boolean findTarget(TreeNode root, int k) {
        
        BSTIterator bst1 = new BSTIterator(root, false);
        BSTIterator bst2 = new BSTIterator(root, true);

        int left = bst1.next();
        int right = bst2.next();

        while(left < right){
            int total = left + right;
            if(total == k) return true;
            else if(total < k) left = bst1.next();
            else  right = bst2.next();
        }
        return false;
    }
}