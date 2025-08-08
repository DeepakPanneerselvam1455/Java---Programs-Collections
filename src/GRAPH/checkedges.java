package GRAPH;
import java.util.*;
public class checkedges {
    Map<Integer, List<Integer>> adj = new HashMap<>();
    public void addEdge(int u, int v) {
        if (!adj.containsKey(u)) adj.put(u, new ArrayList<>());
        if (!adj.containsKey(v)) adj.put(v, new ArrayList<>());
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
    public static void main(String[] args) {
        checkedges g = new checkedges();
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(2, 1);
        g.addEdge(4, 0);
        g.addEdge(5, 0);
        
        for (int v = 1; v <= 5; v++) {
            List<Integer> neighbors;
            if (g.adj.containsKey(v)) {
                neighbors = g.adj.get(v);
            } else {
                neighbors = new ArrayList<>();
            }
            boolean hasNeighbor = false;
            for (int n : neighbors) {
                if (n != v && n >= 1 && n <= 5) {
                    hasNeighbor = true;
                    break;
                }
            }
            System.out.println(v + " : " + hasNeighbor);
        }
    }
}
