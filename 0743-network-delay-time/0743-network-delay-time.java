import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // Step 1: Build the adjacency list
        // Graph is 1-indexed, so we use n + 1
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int w = time[2];
            // u -> v with weight w
            graph.get(u).add(new int[]{v, w});
        }
        
        // Step 2: Dijkstra's Algorithm
        // dist[i] stores the shortest time to reach node i
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0; // Start node takes 0 time
        
        // Min-heap priority queue: [node, time]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{k, 0});
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            int currentTime = current[1];
            
            // Optimization: If we already found a shorter path to u, skip
            if (currentTime > dist[u]) {
                continue;
            }
            
            // Explore neighbors
            for (int[] neighbor : graph.get(u)) {
                int v = neighbor[0];
                int weight = neighbor[1];
                int newTime = currentTime + weight;
                
                // If a shorter path to v is found, update and push to queue
                if (newTime < dist[v]) {
                    dist[v] = newTime;
                    pq.offer(new int[]{v, newTime});
                }
            }
        }
        
        // Step 3: Find the maximum time among all nodes
        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            // If any node is unreachable, return -1
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            maxTime = Math.max(maxTime, dist[i]);
        }
        
        return maxTime;
    }
}