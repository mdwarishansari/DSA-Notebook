import java.util.*;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // Step 1: Build the adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] flight : flights) {
            adj.get(flight[0]).add(new int[]{flight[1], flight[2]});
        }

        // Step 2: Priority Queue storing [cost, city, stops_used]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src, 0});

        // Step 3: 2D array to track min cost to reach a city with a specific number of stops
        // minCost[city][stops]
        int[][] minCost = new int[n][k + 2];
        for (int[] row : minCost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        minCost[src][0] = 0;

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int currentPrice = current[0];
            int currentCity = current[1];
            int currentStops = current[2];

            if (currentCity == dst) {
                return currentPrice;
            }

            // If we've reached max stops, don't expand further
            if (currentStops == k + 1) {
                continue;
            }

            for (int[] neighbor : adj.get(currentCity)) {
                int nextCity = neighbor[0];
                int flightPrice = neighbor[1];
                int nextStops = currentStops + 1;

                // If we found a cheaper way to reach nextCity with this specific number of stops
                if (currentPrice + flightPrice < minCost[nextCity][nextStops]) {
                    minCost[nextCity][nextStops] = currentPrice + flightPrice;
                    pq.offer(new int[]{currentPrice + flightPrice, nextCity, nextStops});
                }
            }
        }

        return -1;
    }
}