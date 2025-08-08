/*DFS Traversal of a Graph */
import java.util.*;
public class GraphTraversals2 {
    public static void dfs(List<List<Integer>> adjacencyList, int startVertex) {
        boolean[] visited = new boolean[adjacencyList.size()];
        Stack<Integer> stack = new Stack<>();
        stack.push(startVertex);
        visited[startVertex] = true;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            System.out.print("Visiting: " + current + "\n");

            for (int neighbor : adjacencyList.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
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

        // Perform DFS
        System.out.println("DFS Traversal starting from vertex 0:");
        dfs(adjacencyList, 0);
    }
}
