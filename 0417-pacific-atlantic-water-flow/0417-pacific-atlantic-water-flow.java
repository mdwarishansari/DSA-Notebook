class Solution {
    // Direction arrays for moving up, down, left, right
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return result;
        }

        int rows = heights.length;
        int cols = heights[0].length;

        // Boolean arrays to track reachability from each ocean
        boolean[][] pacificReachable = new boolean[rows][cols];
        boolean[][] atlanticReachable = new boolean[rows][cols];

        // Step 1: Perform DFS from Pacific Ocean borders (Top row and Left column)
        for (int i = 0; i < rows; i++) {
            dfs(heights, pacificReachable, i, 0);          // Left column
            dfs(heights, atlanticReachable, i, cols - 1);  // Right column
        }
        for (int j = 0; j < cols; j++) {
            dfs(heights, pacificReachable, 0, j);          // Top row
            dfs(heights, atlanticReachable, rows - 1, j);  // Bottom row
        }

        // Step 2: Find cells reachable by BOTH oceans
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (pacificReachable[i][j] && atlanticReachable[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    /**
     * Helper DFS method to mark reachable cells from a specific ocean.
     */
    private void dfs(int[][] heights, boolean[][] reachable, int r, int c) {
        // If this cell is already marked reachable, we've been here. Return to avoid infinite loops.
        if (reachable[r][c]) {
            return;
        }

        // Mark the current cell as reachable
        reachable[r][c] = true;

        // Explore all 4 directions
        for (int[] dir : DIRECTIONS) {
            int newRow = r + dir[0];
            int newCol = c + dir[1];

            // Check bounds
            if (newRow >= 0 && newRow < heights.length && newCol >= 0 && newCol < heights[0].length) {
                // Reverse Flow Logic: We can move to a neighbor only if the neighbor's height
                // is GREATER THAN OR EQUAL TO the current cell's height.
                // (Because in reality, water flows from high to low).
                if (heights[newRow][newCol] >= heights[r][c]) {
                    dfs(heights, reachable, newRow, newCol);
                }
            }
        }
    }
}