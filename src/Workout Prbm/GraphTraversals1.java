/*.BFS Traversal of a Graph */
import java.util.*;
public class GraphTraversals1 {
    public static void bfs(List<List<Integer>> adjacencyList, int startVertex) {
        boolean[] visited = new boolean[adjacencyList.size()];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(startVertex);
        visited[startVertex] = true;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print("Visiting: " + current + "\n");

            for (int neighbor : adjacencyList.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // Adding edges
        adjacencyList.get(0).add(1);
        adjacencyList.get(0).add(4);
        adjacencyList.get(1).add(2);
        adjacencyList.get(1).add(3);
        adjacencyList.get(1).add(4);
        adjacencyList.get(2).add(3);
        adjacencyList.get(3).add(4);

        // Perform BFS
        System.out.println("BFS Traversal starting from vertex 0:");
        bfs(adjacencyList, 0);
    }
}
