/*Count the Number of Connected Components in a Graph */
import java.util.*;
public class Connectivity1 {
    public static int countConnectedComponents(List<List<Integer>> adjacencyList) {
        boolean[] visited = new boolean[adjacencyList.size()];
        int count = 0;

        for (int i = 0; i < adjacencyList.size(); i++) {
            if (!visited[i]) {
                dfs(adjacencyList, i, visited);
                count++;
            }
        }
        return count;
    }

    private static void dfs(List<List<Integer>> adjacencyList, int current, boolean[] visited) {
        visited[current] = true;

        for (int neighbor : adjacencyList.get(current)) {
            if (!visited[neighbor]) {
                dfs(adjacencyList, neighbor, visited);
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
        adjacencyList.get(1).add(2);
        adjacencyList.get(3).add(4);

        // Count connected components
        System.out.println("Number of connected components: " + countConnectedComponents(adjacencyList));
    }
}
