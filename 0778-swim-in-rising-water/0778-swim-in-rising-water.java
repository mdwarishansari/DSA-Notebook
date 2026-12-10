import java.util.PriorityQueue;
import java.util.Arrays;

class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        
        // Directions array to move Up, Down, Left, Right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        // 2D array to keep track of the minimum time (water level) required to reach each cell.
        // Initialize with Integer.MAX_VALUE as we want to find the minimum.
        int[][] minTime = new int[n][n];
        for (int[] row : minTime) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        
        // Priority Queue to process cells with the smallest time (elevation) first.
        // The array stores: [time, row, col]
        // We sort the queue based on time (ascending order).
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        // Start at the top-left cell. The initial time needed is the elevation of the start cell itself.
        minTime[0][0] = grid[0][0];
        pq.offer(new int[]{grid[0][0], 0, 0});
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int currentTime = current[0];
            int r = current[1];
            int c = current[2];
            
            // If we reached the bottom-right cell, return the time.
            // Because it's a min-heap, the first time we pop the destination, it's the minimum time.
            if (r == n - 1 && c == n - 1) {
                return currentTime;
            }
            
            // Explore all 4 neighboring cells
            for (int[] dir : directions) {
                int nextR = r + dir[0];
                int nextC = c + dir[1];
                
                // Check if the neighbor is within the grid bounds
                if (nextR >= 0 && nextR < n && nextC >= 0 && nextC < n) {
                    
                    // The new time required to reach the neighbor is the maximum of:
                    // 1. The time it took to reach the current cell
                    // 2. The elevation of the neighboring cell
                    int newTime = Math.max(currentTime, grid[nextR][nextC]);
                    
                    // If we found a path to the neighbor with a strictly smaller time, update it
                    if (newTime < minTime[nextR][nextC]) {
                        minTime[nextR][nextC] = newTime;
                        pq.offer(new int[]{newTime, nextR, nextC});
                    }
                }
            }
        }
        
        // Fallback (should not be reached since a path always exists in a valid grid)
        return 0;
    }
}