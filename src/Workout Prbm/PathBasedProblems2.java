/*Print All Paths from Source to Destination (DFS) */
import java.util.*;
public class PathBasedProblems2 {   
    public static void printAllPaths(int[][] graph, int source, int destination, boolean[] visited, List<Integer> path) {
        visited[source] = true;
        path.add(source);

        if (source == destination) {
            System.out.println(path);
        } else {
            for (int i = 0; i < graph[source].length; i++) {
                if (graph[source][i] == 1 && !visited[i]) {
                    printAllPaths(graph, i, destination, visited, path);
                }
            }
        }

        path.remove(path.size() - 1);
        visited[source] = false;
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 1, 1, 0},
            {0, 0, 1, 1},
            {0, 0, 0, 1},
            {0, 0, 0, 0}
        };
        
        boolean[] visited = new boolean[graph.length];
        List<Integer> path = new ArrayList<>();
        
        printAllPaths(graph, 0, 3, visited, path);
    }
}