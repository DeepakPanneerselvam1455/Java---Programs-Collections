package GRAPH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class countleafnode {
    Map<Integer, List<Integer>> adj = new HashMap<>();
    public void addEdge(int u, int v) {
        if (!adj.containsKey(u)) {
            adj.put(u, new ArrayList<>());
        }
        adj.get(u).add(v);
        if (!adj.containsKey(v)) {
            adj.put(v, new ArrayList<>());
        }
    }

    public int countLeafNodes() {
        int count = 0;
        for (Map.Entry<Integer, List<Integer>> entry : adj.entrySet()) {
            if (entry.getValue().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public void printGraph() {
        for (Map.Entry<Integer, List<Integer>> entry : adj.entrySet()) {
            int node = entry.getKey();
            List<Integer> neighbors = entry.getValue();
            System.out.println(node + " -> " + neighbors);
        }
    }

    public static void main(String[] args) {
        countleafnode g = new countleafnode();
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(4, 2);
        int leafCount = g.countLeafNodes();
        System.out.println("Number of leaf nodes: " + leafCount);

    }
}
