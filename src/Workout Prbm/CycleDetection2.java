/*Detect Cycle in a Directed Graph  */
import java.util.*;
public class CycleDetection2 {
    public static boolean hasCycleDFS(List<List<Integer>> adjacencyList) {
        boolean[] visited = new boolean[adjacencyList.size()];
        boolean[] recStack = new boolean[adjacencyList.size()];
        for (int i = 0; i < adjacencyList.size(); i++) {
            if (!visited[i]) {
                if (dfs(adjacencyList, i, visited, recStack)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(List<List<Integer>> adjacencyList, int current, boolean[] visited, boolean[] recStack) {
        visited[current] = true;
        recStack[current] = true;

        for (int neighbor : adjacencyList.get(current)) {
            if (!visited[neighbor]) {
                if (dfs(adjacencyList, neighbor, visited, recStack)) {
                    return true;
                }
            } else if (recStack[neighbor]) {
                return true;
            }
        }
        recStack[current] = false;
        return false;
    }

    public static void main(String[] args) {
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // Adding edges
        adjacencyList.get(0).add(1);
        adjacencyList.get(1).add(2);
        adjacencyList.get(2).add(0);
        adjacencyList.get(1).add(3);
        adjacencyList.get(3).add(4);

        // Check for cycles
        System.out.println("Cycle detected (DFS): " + hasCycleDFS(adjacencyList));
    }
}
