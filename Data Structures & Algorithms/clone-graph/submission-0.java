/*
Definition for a Node.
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
    Map<Node, Node> cloneMap = new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node == null || node.neighbors == null) { return node; }
        
        if(cloneMap.containsKey(node)) {
            return cloneMap.get(node);
        }
        else {
            List<Node> neighbors = node.neighbors;
            ArrayList<Node> clonedNeighborList = new ArrayList<>();
             Node cloneNode = new Node(node.val, clonedNeighborList);
          //  cloneNode.neighbors = clonedNeighborList;
            cloneMap.put(node, cloneNode);
            for(Node neighbor : neighbors) {
                Node cloneNeighbor = cloneGraph(neighbor);
                clonedNeighborList.add(cloneNeighbor);
            }
           
            return cloneNode;
        }
    }
}