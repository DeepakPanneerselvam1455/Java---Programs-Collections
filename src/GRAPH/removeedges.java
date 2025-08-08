package GRAPH;
import java.util.*;
public class removeedges {
    Map<Integer, List<Integer>> adj = new HashMap<>();
    public void addEdge(int u, int v) {
        if (!adj.containsKey(u)) {
            adj.put(u, new ArrayList<>());
        }
        if (!adj.containsKey(v)) {
            adj.put(v, new ArrayList<>());
        }
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public void removeEdge(int u, int v) {
        if (adj.containsKey(u)) {
            adj.get(u).remove((Integer) v);
        }
        if (adj.containsKey(v)) {
            adj.get(v).remove((Integer) u);
        }
    }

    public void printGraph() {
        for (Map.Entry<Integer, List<Integer>> entry : adj.entrySet()) {
            int node = entry.getKey();
            List<Integer> neighbors = entry.getValue();
            System.out.println(node + " -> " + neighbors);
        }
    }

    public static void main(String[] args) {
        removeedges g = new removeedges();

        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(4, 5);
        System.out.println("Graph before removing edges:");
        g.printGraph();

        g.removeEdge(2, 3);
        System.out.println("\nGraph after removing edges:");
        g.printGraph();
    }
}
