import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> allPaths = new ArrayList<>();
        // Current path being explored, starting at source node 0
        List<Integer> currentPath = new ArrayList<>();
        currentPath.add(0);

        // Target node is n - 1
        int target = graph.length - 1;
        dfs(0, target, graph, currentPath, allPaths);

        return allPaths;
    }

    private void dfs(
        int node,
        int target,
        int[][] graph,
        List<Integer> currentPath,
        List<List<Integer>> allPaths
    ) {
        // Base case: reached the target node, record a copy of the path
        if (node == target) {
            allPaths.add(new ArrayList<>(currentPath));
            return;
        }

        // Explore all outgoing neighbors from the current node
        for (int nextNode : graph[node]) {
            currentPath.add(nextNode);
            dfs(nextNode, target, graph, currentPath, allPaths);
            // Backtrack: remove nextNode before trying the next neighbor
            currentPath.remove(currentPath.size() - 1);
        }
    }
}
