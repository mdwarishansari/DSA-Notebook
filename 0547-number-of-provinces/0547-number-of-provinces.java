class Solution {

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length; // Total number of cities (0 to n - 1)
        boolean[] visited = new boolean[n]; // Tracks cities already grouped into a province
        int provinces = 0; // Counts total connected components (provinces)

        // Iterate through every city as a potential starting point of a province
        for (int city = 0; city < n; city++) {
            // If this city hasn't been visited yet, it starts a new province
            if (!visited[city]) {
                provinces++;
                // Mark all cities directly or indirectly reachable from this city
                dfs(isConnected, visited, city);
            }
        }

        return provinces;
    }

    private void dfs(int[][] isConnected, boolean[] visited, int currentCity) {
        visited[currentCity] = true; // Mark the current city as visited

        // Check all other cities to find direct connections
        for (int neighbor = 0; neighbor < isConnected.length; neighbor++) {
            // A direct connection exists when isConnected[currentCity][neighbor] == 1
            if (isConnected[currentCity][neighbor] == 1 && !visited[neighbor]) {
                dfs(isConnected, visited, neighbor);
            }
        }
    }
}