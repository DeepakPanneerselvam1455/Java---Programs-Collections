import java.util.*;

public class MinimumSpanningTree {
    static class Edge implements Comparable<Edge> {
        int source, destination, weight;
        Edge(int s, int d, int w) {
            source = s;
            destination = d;
            weight = w;
        }

        public int compareTo(Edge other) {
            return this.weight - other.weight;
        }
    }

    static int find(int[] parent, int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent, parent[i]);
    }

    static void union(int[] parent, int[] rank, int x, int y) {
        int xroot = find(parent, x);
        int yroot = find(parent, y);

        if (rank[xroot] < rank[yroot])
            parent[xroot] = yroot;
        else if (rank[xroot] > rank[yroot])
            parent[yroot] = xroot;
        else {
            parent[yroot] = xroot;
            rank[xroot]++;
        }
    }

    public static void main(String[] args) {
        int V = 5;
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        Collections.sort(edges);

        int[] parent = new int[V];
        int[] rank = new int[V];

        for (int i = 0; i < V; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        List<Edge> mst = new ArrayList<>();

        for (Edge edge : edges) {
            int u = find(parent, edge.source);
            int v = find(parent, edge.destination);

            if (u != v) {
                mst.add(edge);
                union(parent, rank, u, v);
            }
        }

        System.out.println("Edges in Minimum Spanning Tree:");
        for (Edge e : mst) {
            System.out.println(e.source + " - " + e.destination + " : " + e.weight);
        }
    }
}
// This code implements Kruskal's algorithm to find the Minimum Spanning Tree (MST) of a graph.