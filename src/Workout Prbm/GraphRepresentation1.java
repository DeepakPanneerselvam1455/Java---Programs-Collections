/*Graph Representation using Adjacency Matrix */
public class GraphRepresentation1 {
    private int[][] adjacencyMatrix;

    public GraphRepresentation1(int numVertices) {
        adjacencyMatrix = new int[numVertices][numVertices];
    }

    public void addEdge(int source, int destination) {
        adjacencyMatrix[source][destination] = 1;
        adjacencyMatrix[destination][source] = 1; // For undirected graph
    }

    public void removeEdge(int source, int destination) {
        adjacencyMatrix[source][destination] = 0;
        adjacencyMatrix[destination][source] = 0; // For undirected graph
    }

    public boolean hasEdge(int source, int destination) {
        return adjacencyMatrix[source][destination] == 1;
    }

    public void printGraph() {
        for (int i = 0; i < adjacencyMatrix.length; i++) {
            System.out.print("Vertex " + i + ": ");
            for (int j = 0; j < adjacencyMatrix[i].length; j++) {
                if (adjacencyMatrix[i][j] == 1) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        GraphRepresentation1 graph = new GraphRepresentation1(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        graph.printGraph();

        System.out.println("Has edge between 1 and 3: " + graph.hasEdge(1, 3));
        graph.removeEdge(1, 3);
        System.out.println("Has edge between 1 and 3 after removal: " + graph.hasEdge(1, 3));
    }
}
