class Solution {
    // Class to implement Disjoint Set Union (Union-Find)
    class DSU {
        int[] parent;
        int[] rank;

        public DSU(int size) {
            parent = new int[size];
            rank = new int[size];
            // Initialize each node as its own parent (self-loop)
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 1; // Initial rank is 1
            }
        }

        // Find operation with Path Compression
        public int find(int x) {
            // If x is the root of its set, return x
            if (parent[x] == x) {
                return x;
            }
            // Path compression: point the node directly to its root
            // This flattens the tree and speeds up future operations
            return parent[x] = find(parent[x]);
        }

        // Union operation with Union by Rank
        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            // If they have the same root, they are already connected.
            // Adding an edge between them would create a cycle.
            if (rootX == rootY) {
                return false; 
            }

            // Attach the smaller rank tree under the larger rank tree
            // to keep the overall tree depth minimal.
            if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            return true;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        // The graph has nodes labeled from 1 to n. 
        // Since there are n edges, the number of nodes is also n.
        // We create a DSU of size n + 1 to handle 1-based indexing easily.
        int n = edges.length;
        DSU dsu = new DSU(n + 1);

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // Try to union the two nodes.
            // If union returns false, it means u and v are already connected,
            // so this edge creates a cycle and is the redundant one.
            if (!dsu.union(u, v)) {
                return edge;
            }
        }

        // Should not reach here given the problem constraints
        return new int[0];
    }
}