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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();

        findPath(root, 0, targetSum, result, currentPath);

        return result;
    }

    public void findPath(TreeNode root, int sum, int target, List<List<Integer>> result, List<Integer> currentPath){

        if(root == null) return;

        sum += root.val;
        currentPath.add(root.val);

        if(root.left == null && root.right == null){
            if(sum == target){
                result.add(new ArrayList<>(currentPath));
            } 
        }
        findPath(root.left, sum, target, result, currentPath);
        findPath(root.right, sum, target, result, currentPath);
        currentPath.remove(currentPath.size()-1);
    }
}