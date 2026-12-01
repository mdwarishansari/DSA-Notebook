class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        // colors array to keep track of node colors.
        // 0: uncolored, 1: color A, -1: color B
        int[] colors = new int[n];
        
        // The graph might be disconnected, so we iterate through all nodes
        for (int i = 0; i < n; i++) {
            // If the node is uncolored, start a BFS from it
            if (colors[i] == 0) {
                Queue<Integer> queue = new LinkedList<>();
                queue.offer(i);
                colors[i] = 1; // Start by coloring the first node with color 1
                
                while (!queue.isEmpty()) {
                    int curr = queue.poll();
                    
                    // Check all adjacent nodes
                    for (int neighbor : graph[curr]) {
                        if (colors[neighbor] == 0) {
                            // If the neighbor is uncolored, color it with the opposite color
                            colors[neighbor] = -colors[curr];
                            queue.offer(neighbor);
                        } else if (colors[neighbor] == colors[curr]) {
                            // If the neighbor is already colored with the SAME color, conflict!
                            return false;
                        }
                    }
                }
            }
        }
        
        // If we successfully colored all components without conflicts, it's bipartite
        return true;
    }
}