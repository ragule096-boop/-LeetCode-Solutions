/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {

        StringBuilder result = new StringBuilder();
        preOrder(root, result);
        return result.toString();

    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] string = data.split(",");

        return deserializeTree(string);

    }

    public void preOrder(TreeNode root, StringBuilder text){

        if(root == null){
            text.append("N,");
            return;
        }

        text.append(root.val).append(",");
        preOrder(root.left, text);
        preOrder(root.right, text);
    }

    private int i=0;

    public TreeNode deserializeTree(String[] string){

        if(string[i].equals("N")){
            i++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(string[i]));
        i++;
        node.left = deserializeTree(string);
        node.right = deserializeTree(string);
        return node;
    }


        
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;