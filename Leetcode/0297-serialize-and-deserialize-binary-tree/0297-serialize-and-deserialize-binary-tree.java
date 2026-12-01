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

    int index;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {

        if(root == null) return "";
        StringBuilder serializedString = new StringBuilder();
        preOrder(serializedString, root);
        return serializedString.toString();

    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        if(data == null || data.length() == 0) return null;

        index = 0;
        String[] splittedString = data.split(",");
        return deserializeTree(splittedString);
    }


    public void preOrder(StringBuilder string, TreeNode root){

        if(root == null){
            string.append("N,");
            return;
        }

        string.append(root.val).append(",");
        preOrder(string, root.left);
        preOrder(string, root.right);
    }

    public TreeNode deserializeTree(String[] data){

        if(data[index].equals("N")){
            index++;
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(data[index]));
        index++;
        node.left = deserializeTree(data);
        node.right = deserializeTree(data);
        return node;
    }

}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));