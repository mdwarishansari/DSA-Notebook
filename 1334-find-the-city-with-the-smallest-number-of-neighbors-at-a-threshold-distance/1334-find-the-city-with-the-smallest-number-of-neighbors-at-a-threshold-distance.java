import java.util.Arrays;

class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Step 1: Initialize the distance matrix.
        // We use a large value (10^9) to represent infinity (no direct path).
        int INF = 1_000_000_000;
        int[][] dist = new int[n][n];

        // Initialize the matrix:
        // - Distance to self is 0.
        // - Distance to others is INF.
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }

        // Step 2: Populate the matrix with direct edges from the input.
        // Since edges are bidirectional, we update both dist[from][to] and dist[to][from].
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            dist[u][v] = w;
            dist[v][u] = w;
        }

        // Step 3: Floyd-Warshall Algorithm.
        // We iterate through every possible intermediate node 'k'.
        // Then we check if the path from 'i' to 'j' via 'k' is shorter than the current known path.
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Update distance if a shorter path is found
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }

        // Step 4: Find the city with the smallest number of neighbors within the threshold.
        int minReachableCount = n; // Start with a high number
        int resultCity = -1;

        for (int i = 0; i < n; i++) {
            int count = 0;
            // Count how many cities 'j' are reachable from 'i' within the threshold
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= distanceThreshold) {
                    count++;
                }
            }

            // Logic to determine the best city:
            // 1. If the current city 'i' has FEWER reachable neighbors, it's better.
            // 2. If the counts are EQUAL, we pick the city with the LARGER index.
            // Since we iterate 0 to n-1, if counts are equal, the current 'i' is larger,
            // so we can update the result.
            if (count <= minReachableCount) {
                minReachableCount = count;
                resultCity = i;
            }
        }

        return resultCity;
    }
}