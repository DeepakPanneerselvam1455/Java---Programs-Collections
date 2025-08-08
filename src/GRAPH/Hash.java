package GRAPH;
import java.util.*;
public class Hash {
    // create a code to count the number of vertices and edges in a graph using HashMap
    private HashMap<Integer, Integer> vertexCount;
    private int edgeCount;

    public Hash() {
        vertexCount = new HashMap<>();
        edgeCount = 0;
    }

    public void addVertex(int vertex) {
        vertexCount.put(vertex, 0);
    }

    public void addEdge(int source, int destination) {
        if (vertexCount.containsKey(source) && vertexCount.containsKey(destination)) {
            vertexCount.put(source, vertexCount.get(source) + 1);
            edgeCount++;
        }
    }

    public int getVertexCount() {
        return vertexCount.size();
    }

    public int getEdgeCount() {
        return edgeCount;
    }   

    public Set<Integer> getVertices() {
        return vertexCount.keySet();
    }
    public int getDegree(int vertex) {
        return vertexCount.getOrDefault(vertex, 0);
    }
    public static void main(String[] args) {
        Hash graph = new Hash();
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(1, 3);

        System.out.println("Number of vertices: " + graph.getVertexCount());
        System.out.println("Number of edges: " + graph.getEdgeCount());
        System.out.println("Vertices: " + graph.getVertices());
        System.out.println("Degree of vertex 1: " + graph.getDegree(1));
    }
}
