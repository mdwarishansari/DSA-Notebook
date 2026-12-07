class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) return 0;

        // minDist[i] stores the minimum distance from point i to the current MST.
        // Initialize with maximum value so the first comparison works correctly.
        int[] minDist = new int[n];
        java.util.Arrays.fill(minDist, Integer.MAX_VALUE);
        
        // visited[i] is true if point i is already part of the MST
        boolean[] visited = new boolean[n];
        
        int totalCost = 0;
        int edgesAdded = 0;

        // Start with the first point (index 0) as part of the MST
        minDist[0] = 0;

        // We need to connect exactly 'n' points (n-1 edges)
        while (edgesAdded < n) {
            int currNode = -1;
            int currMinDist = Integer.MAX_VALUE;

            // Step 1: Find the unvisited point with the smallest distance to the MST
            for (int i = 0; i < n; i++) {
                if (!visited[i] && minDist[i] < currMinDist) {
                    currMinDist = minDist[i];
                    currNode = i;
                }
            }

            // Step 2: Add this point to the MST
            visited[currNode] = true;
            totalCost += currMinDist;
            edgesAdded++;

            // Step 3: Update the distances of all other unvisited points
            // to include the newly added currNode
            for (int nextNode = 0; nextNode < n; nextNode++) {
                if (!visited[nextNode]) {
                    int dist = Math.abs(points[currNode][0] - points[nextNode][0]) 
                             + Math.abs(points[currNode][1] - points[nextNode][1]);
                    
                    // If connecting via currNode is cheaper, update minDist
                    if (dist < minDist[nextNode]) {
                        minDist[nextNode] = dist;
                    }
                }
            }
        }

        return totalCost;
    }
}