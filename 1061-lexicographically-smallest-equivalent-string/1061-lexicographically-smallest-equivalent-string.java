class Solution {
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        // There are 26 lowercase English letters
        // parent[i] represents the parent of character (char)('a' + i)
        int[] parent = new int[26];
        
        // Initialize each character to be its own parent
        for (int i = 0; i < 26; i++) {
            parent[i] = i;
        }

        // Iterate through the equivalence pairs and union them
        for (int i = 0; i < s1.length(); i++) {
            int char1 = s1.charAt(i) - 'a';
            int char2 = s2.charAt(i) - 'a';
            union(parent, char1, char2);
        }

        // Build the result string
        StringBuilder sb = new StringBuilder();
        for (char c : baseStr.toCharArray()) {
            int charIdx = c - 'a';
            // Find the root (which is the smallest equivalent character)
            int rootIdx = find(parent, charIdx);
            sb.append((char) (rootIdx + 'a'));
        }

        return sb.toString();
    }

    /**
     * Find operation with Path Compression.
     * Returns the root index of the given character index.
     */
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            // Path compression: recursively find root and update the parent
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    /**
     * Union operation.
     * To make it easy to get the lexicographically smallest character,
     * we always make the smaller character the parent of the larger one.
     */
    private void union(int[] parent, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);

        if (rootX != rootY) {
            // If rootX is smaller, make it the parent of rootY
            if (rootX < rootY) {
                parent[rootY] = rootX;
            } else {
                // If rootY is smaller, make it the parent of rootX
                parent[rootX] = rootY;
            }
        }
    }
}