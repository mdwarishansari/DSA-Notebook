class Solution {

    public int longestCycle(int[] edges) {
        int n = edges.length;

        // Tracks whether a node has already been fully processed (either part
        // of an earlier traversal or leading into a dead end / already-seen cycle)
        boolean[] visited = new boolean[n];

        // Records the step number when a node was first visited in the current path
        int[] dist = new int[n];

        int maxCycleLength = -1;

        for (int start = 0; start < n; start++) {
            if (visited[start]) {
                continue;
            }

            int current = start;
            int step = 0;

            // Map nodes visited in *this* walk to their step index
            // (using a local map avoids clearing an array every iteration)
            java.util.Map<Integer, Integer> pathStep = new java.util.HashMap<>();

            while (current != -1) {
                // Case 1: We encountered a node already visited in the current walk -> cycle found!
                if (pathStep.containsKey(current)) {
                    int cycleLength = step - pathStep.get(current);
                    maxCycleLength = Math.max(maxCycleLength, cycleLength);
                    break;
                }

                // Case 2: We reached a node already finalized in a previous walk;
                // no new cycle can be formed from here.
                if (visited[current]) {
                    break;
                }

                // Record current node in this path and advance
                pathStep.put(current, step++);
                current = edges[current];
            }

            // Mark all nodes explored in this walk as visited so we never re-traverse them
            for (int node : pathStep.keySet()) {
                visited[node] = true;
            }
        }

        return maxCycleLength;
    }
}