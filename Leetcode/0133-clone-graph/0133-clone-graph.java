/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    private Map<Node,Node> oldToNewNode;
    public Node cloneGraph(Node node) {

        if(node == null) return node;

        oldToNewNode = new HashMap<>();

        return cloneNode(node, oldToNewNode);
    }

    public Node cloneNode(Node node, Map<Node,Node> oldToNewNode){

        if(oldToNewNode.containsKey(node)) return oldToNewNode.get(node);

        Node copy = new Node(node.val);
        oldToNewNode.put(node, copy);

        for(Node neighbor : node.neighbors){
            copy.neighbors.add(cloneNode(neighbor, oldToNewNode));
        }
        return copy;

    }
}