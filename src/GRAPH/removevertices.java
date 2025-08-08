package GRAPH;

import java.util.*;

public class removevertices {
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

    public void removeVertex(int vertex) {
        if (adj.containsKey(vertex)) {
            for (int neighbor : adj.get(vertex)) adj.get(neighbor).remove((Integer) vertex);
            adj.remove(vertex);
        }
    }
    public void printGraph() {
        for (Map.Entry<Integer, List<Integer>> entry : adj.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        removevertices g = new removevertices();

        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 4);
        g.addEdge(4, 5);

        System.out.println("Graph before removals:");
        g.printGraph();

        g.removeVertex(4);        
        System.out.println("\nGraph after removals:");
        g.printGraph();
    }
}
