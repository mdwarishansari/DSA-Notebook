import java.util.*;

class Solution {

    private int timer = 0;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        // Build adjacency list for the undirected graph
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (List<Integer> edge : connections) {
            int u = edge.get(0);
            int v = edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // disc[u]: time when node u was first visited during DFS
        int[] disc = new int[n];
        Arrays.fill(disc, -1);

        // low[u]: earliest discovery time reachable from subtree rooted at u
        // (including back-edges)
        int[] low = new int[n];

        List<List<Integer>> criticalEdges = new ArrayList<>();

        // Run DFS from unvisited nodes (handles disconnected components if any)
        for (int i = 0; i < n; i++) {
            if (disc[i] == -1) {
                dfs(i, -1, disc, low, adj, criticalEdges);
            }
        }

        return criticalEdges;
    }

    private void dfs(
        int u,
        int parent,
        int[] disc,
        int[] low,
        List<List<Integer>> adj,
        List<List<Integer>> criticalEdges
    ) {
        disc[u] = low[u] = timer++;

        for (int v : adj.get(u)) {
            // Skip the edge leading back to the immediate parent in the DFS tree
            if (v == parent) {
                continue;
            }

            if (disc[v] == -1) {
                // Tree edge: explore v
                dfs(v, u, disc, low, adj, criticalEdges);

                // Propagate the earliest reachable ancestor up from child v
                low[u] = Math.min(low[u], low[v]);

                // If no node in v's subtree can reach u or an ancestor of u,
                // removing edge (u, v) disconnects v's subtree -> critical connection
                if (low[v] > disc[u]) {
                    criticalEdges.add(Arrays.asList(u, v));
                }
            } else {
                // Back-edge to an already discovered node: update low[u]
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }
}