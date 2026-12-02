import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Node {
    int val;
    List<Node> neighbors;

    Node(int val) {
        this.val = val;
        this.neighbors = new ArrayList<>();
    }
}

class Solution {

    public Node cloneGraph(Node node) {

        // If graph is empty
        if (node == null) {
            return null;
        }

        HashMap<Node, Node> map = new HashMap<>();
        return cloneGraph(node, map);
    }

    private Node cloneGraph(Node node, HashMap<Node, Node> map) {
        // If this node is already cloned
        if (map.containsKey(node)) {
            return map.get(node);
        }

        // Create a new clone
        Node clone = new Node(node.val);

        // Store original node -> cloned node
        map.put(node, clone);

        // Clone all neighbors
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor, map));
        }

        return clone;
    }
}