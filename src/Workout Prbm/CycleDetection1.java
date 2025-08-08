/*Detect Cycle in an Undirected Graph (DFS/BFS) */
import java.util.*;
public class CycleDetection1 {
    public static boolean hasCycleDFS(List<List<Integer>> adjacencyList) {
        boolean[] visited = new boolean[adjacencyList.size()];
        for (int i = 0; i < adjacencyList.size(); i++) {
            if (!visited[i]) {
                if (dfs(adjacencyList, i, visited, -1))  {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(List<List<Integer>> adjacencyList, int current, boolean[] visited, int parent) {
        visited[current] = true;
        for (int neighbor : adjacencyList.get(current)) {
            if (!visited[neighbor]) {
                if (dfs(adjacencyList, neighbor, visited, current)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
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
        adjacencyList.get(4).add(1);
        adjacencyList.get(1).add(4);

        // Check for cycles
        System.out.println("Cycle detected (DFS): " + hasCycleDFS(adjacencyList));
    }
}
