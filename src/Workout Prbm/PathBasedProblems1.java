/*Shortest Path in an Unweighted Graph using BFS */
import java.util.*;
public class PathBasedProblems1 {   
    public static void bfsShortestPath(List<List<Integer>> adjacencyList, int startVertex) {
        boolean[] visited = new boolean[adjacencyList.size()];
        int[] distance = new int[adjacencyList.size()];
        Arrays.fill(distance, -1); // Initialize distances to -1
        Queue<Integer> queue = new LinkedList<>();
        
        queue.offer(startVertex);
        visited[startVertex] = true;
        distance[startVertex] = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visiting: " + current + ", Distance from start: " + distance[current]);

            for (int neighbor : adjacencyList.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[current] + 1; // Update distance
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

        // Perform BFS for shortest path
        System.out.println("BFS Shortest Path starting from vertex 0:");
        bfsShortestPath(adjacencyList, 0);
    }
}
