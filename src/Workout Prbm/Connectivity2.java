// Check if the Graph is a Tree
import java.util.*;
public class Connectivity2 {
    public static boolean isTree(List<List<Integer>> adjacencyList) {
        boolean[] visited = new boolean[adjacencyList.size()];
        if (hasCycleDFS(adjacencyList, visited, 0, -1)) {
            return false; // Cycle detected
        }
        for (boolean v : visited) {
            if (!v) return false; // Not all vertices are visited
        }
        return true; // No cycle and all vertices are connected
    }

    private static boolean hasCycleDFS(List<List<Integer>> adjacencyList, boolean[] visited, int current, int parent) {
        visited[current] = true;
        for (int neighbor : adjacencyList.get(current)) {
            if (!visited[neighbor]) {
                if (hasCycleDFS(adjacencyList, visited, neighbor, current)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true; // Cycle detected
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // Adding edges
        adjacencyList.get(0).add(1);
        adjacencyList.get(1).add(0);
        adjacencyList.get(1).add(2);
        adjacencyList.get(2).add(1);
        adjacencyList.get(2).add(3);
        adjacencyList.get(3).add(2);
        adjacencyList.get(3).add(4); 
        adjacencyList.get(4).add(3);

        // Check if the graph is a tree
        System.out.println("Is the graph a tree? " + isTree(adjacencyList));
    }
}
