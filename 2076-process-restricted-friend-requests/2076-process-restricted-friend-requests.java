class Solution {

    // Disjoint Set Union (Union-Find) helper to track connected friend groups
    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            // Initially, every person is in their own component
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        // Finds the representative root of x with path compression
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        // Merges the components containing a and b if they are different
        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return;
            }

            // Attach smaller tree under larger tree to keep height balanced
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] result = new boolean[requests.length];

        // Process each friend request sequentially
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = dsu.find(u);
            int rootV = dsu.find(v);

            // Already in the same friend group -> request succeeds immediately
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Check if merging rootU and rootV would link any restricted pair (x, y)
            for (int[] pair : restrictions) {
                int rootX = dsu.find(pair[0]);
                int rootY = dsu.find(pair[1]);

                boolean blocksMerge =
                        (rootX == rootU && rootY == rootV) ||
                        (rootX == rootV && rootY == rootU);

                if (blocksMerge) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                dsu.union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}