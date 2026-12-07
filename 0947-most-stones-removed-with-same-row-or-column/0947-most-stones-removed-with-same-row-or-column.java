import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public int removeStones(int[][] stones) {
        // The maximum coordinate value is 10^4. 
        // We offset columns by 10001 to ensure row and column IDs never overlap.
        int offset = 10001; 
        UnionFind uf = new UnionFind();

        for (int[] stone : stones) {
            int row = stone[0];
            int col = stone[1] + offset;
            // Union the row and column that this stone connects
            uf.union(row, col);
        }

        // Use a Set to store the unique root nodes (representing connected components)
        Set<Integer> uniqueRoots = new HashSet<>();
        
        // Iterate over the keys, not the values, to avoid ConcurrentModification issues
        for (Integer node : uf.parent.keySet()) {
            // Find the absolute root for each node and add it to the set
            uniqueRoots.add(uf.find(node));
        }

        // Max stones removed = total stones - number of connected components
        return stones.length - uniqueRoots.size();
    }

    // Inner class for Union-Find (Disjoint Set Union)
    class UnionFind {
        // Maps a node (row or column ID) to its parent
        Map<Integer, Integer> parent;

        public UnionFind() {
            this.parent = new HashMap<>();
        }

        // Find operation with path compression
        public int find(int x) {
            // If x is not in the map, it's a new isolated node, so it's its own parent
            if (!parent.containsKey(x)) {
                parent.put(x, x);
            }
            // Path compression: point the node directly to the root
            if (x != parent.get(x)) {
                parent.put(x, find(parent.get(x)));
            }
            return parent.get(x);
        }

        // Union operation: connect the roots of x and y
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            // If they don't have the same root, merge them
            if (rootX != rootY) {
                parent.put(rootX, rootY);
            }
        }
    }
}