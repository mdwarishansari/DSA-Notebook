import java.util.*;

class Solution {
    // Instance variable for the parent array in Union-Find
    private int[] parent;

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        // Maps to track the name for each email and assign a unique ID
        Map<String, String> emailToName = new HashMap<>();
        Map<String, Integer> emailToId = new HashMap<>();
        
        // Initialize the parent array. 
        // The maximum number of unique emails won't exceed 10 * 1000 = 10000 based on typical constraints.
        parent = new int[10000];
        // CRITICAL FIX: Initialize each node to be its own parent
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        int idCounter = 0;

        // Step 1 & 2: Build the mapping and perform Union operations
        for (List<String> account : accounts) {
            String name = account.get(0);
            
            // Iterate through emails starting from index 1
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                
                // If we haven't seen this email before, assign it a new ID
                if (!emailToId.containsKey(email)) {
                    emailToId.put(email, idCounter++);
                    emailToName.put(email, name);
                }
                
                // Union the first email of this account with every other email in this account.
                // This effectively connects all emails belonging to this account.
                if (i > 1) {
                    union(emailToId.get(account.get(1)), emailToId.get(email));
                }
            }
        }

        // Step 3: Group emails by their root parent ID
        Map<Integer, List<String>> idToEmails = new HashMap<>();
        for (String email : emailToId.keySet()) {
            int rootId = find(emailToId.get(email));
            
            // Put the email into the list corresponding to its root ID
            idToEmails.putIfAbsent(rootId, new ArrayList<>());
            idToEmails.get(rootId).add(email);
        }

        // Step 4: Build the final result
        List<List<String>> result = new ArrayList<>();
        for (List<String> emails : idToEmails.values()) {
            // Sort the emails lexicographically
            Collections.sort(emails);
            
            // Get the name using any email from the group (they all share the same name)
            String name = emailToName.get(emails.get(0));
            
            List<String> mergedAccount = new ArrayList<>();
            mergedAccount.add(name);
            mergedAccount.addAll(emails);
            
            result.add(mergedAccount);
        }

        return result;
    }

    // --- Union-Find (DSU) Helper Methods ---
    
    private int find(int x) {
        // Path compression: directly attach nodes to the root to speed up future finds
        if (parent[x] != x) {
            parent[x] = find(parent[x]); 
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        // If they belong to different sets, merge them
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}