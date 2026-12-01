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

    public static TreeNode dfs(int parent, Map<Integer, List<int[]>> adjList){

        TreeNode root = new TreeNode(parent);

        for(int[] child : adjList.getOrDefault(parent, new ArrayList<>())){
            int ch = child[0];
            int isLeftOrRight = child[1];
            if(isLeftOrRight == 1){
                root.left = dfs(ch, adjList);
            }
            else{
                root.right = dfs(ch, adjList);
            }
        }
        return root;
    }

    public TreeNode createBinaryTree(int[][] descriptions) {

        int parent = Integer.MAX_VALUE;

        Set<Integer> visited = new HashSet<>();
        for(int[] description : descriptions){
            visited.add(description[1]);
        }

        for(int[] description : descriptions){
            if(!visited.contains(description[0])) {
                parent = description[0];
                break;
            }
        }

        Map<Integer, List<int[]>> adjList = new HashMap<>();

        for(int[] description : descriptions){
            int parentNode = description[0];
            int childNode = description[1];
            int isLeftOrRightChild = description[2];
            if(!adjList.containsKey(parentNode)){
                adjList.put(parentNode, new ArrayList<>());
            }
            List<int[]> child = adjList.get(parentNode);
            child.add(new int[]{childNode, isLeftOrRightChild});

        }
        return dfs(parent, adjList);
    }
}