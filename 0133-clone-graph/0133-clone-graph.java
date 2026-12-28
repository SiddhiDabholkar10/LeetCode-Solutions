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
    Map<Node, Node> clones = new HashMap<>(); //store every nodes copy
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        return dfs(node);
    }
    public Node dfs(Node node){
        //already cloned
        if(clones.containsKey(node)) return clones.get(node);

        // make the node key  and copy first
        Node copy = new Node(node.val);
        clones.put(node, copy);

        //Go through each neighbor of the original node, one at a time.
        for (Node neighbor : node.neighbors){
            //Give it an original neighbor and get back that neighbor's copy, either newly made or already in the map.
            copy.neighbors.add(dfs(neighbor));
        }
        return copy;

    }
}