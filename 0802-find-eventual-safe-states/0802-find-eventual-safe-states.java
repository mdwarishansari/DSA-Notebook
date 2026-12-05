import java.util.*;

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        
        // We will use three states to represent the condition of each node:
        // 0 = Unvisited
        // 1 = Visiting (currently in the current DFS path)
        // 2 = Safe (verified to only lead to terminal nodes)
        int[] state = new int[n];
        
        List<Integer> safeNodes = new ArrayList<>();
        
        // Iterate through every node in the graph
        for (int i = 0; i < n; i++) {
            // If the DFS from node i confirms it is safe, add it to our result list
            if (dfs(i, graph, state)) {
                safeNodes.add(i);
            }
        }
        
        // The nodes are added in ascending order since we looped from 0 to n-1
        return safeNodes;
    }
    
    // Helper function to perform DFS and determine if a node is safe
    private boolean dfs(int node, int[][] graph, int[] state) {
        // If the node is currently being visited, we found a cycle.
        // A cycle means it's not a safe node.
        if (state[node] == 1) {
            return false;
        }
        
        // If the node has already been verified as safe in a previous traversal,
        // we can return true immediately (memoization).
        if (state[node] == 2) {
            return true;
        }
        
        // Mark the current node as Visiting
        state[node] = 1;
        
        // Traverse all adjacent nodes (outgoing edges)
        for (int neighbor : graph[node]) {
            // If any path from the neighbor is not safe, then the current node is not safe
            if (!dfs(neighbor, graph, state)) {
                return false; 
            }
        }
        
        // If we explored all paths and none resulted in a cycle, 
        // this node is safe. Mark it as Safe (2).
        state[node] = 2;
        return true;
    }
}