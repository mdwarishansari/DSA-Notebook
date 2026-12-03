import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to items that don't belong to any group (-1)
        int newGroupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = newGroupCount++;
            }
        }

        // 2. Build Graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        int[] itemInDegree = new int[n];

        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < newGroupCount; i++) groupGraph.add(new ArrayList<>());
        int[] groupInDegree = new int[newGroupCount];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemInDegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupInDegree[group[i]]++;
                }
            }
        }

        // 3. Topological Sort for Groups
        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree);
        if (sortedGroups.size() != newGroupCount) return new int[0]; // Cycle

        // 4. Topological Sort for Items + Bucketing (Optimization)
        // We sort all items, but we immediately store them into buckets by their group ID.
        List<List<Integer>> groupToItems = new ArrayList<>();
        for (int i = 0; i < newGroupCount; i++) groupToItems.add(new ArrayList<>());

        Queue<Integer> queue = new LinkedList<>();
        int[] localItemInDegree = itemInDegree.clone();
        for (int i = 0; i < n; i++) {
            if (localItemInDegree[i] == 0) queue.offer(i);
        }

        int processedItems = 0;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            processedItems++;
            
            // Add item to its group's bucket
            groupToItems.get(group[curr]).add(curr);

            for (int neighbor : itemGraph.get(curr)) {
                localItemInDegree[neighbor]--;
                if (localItemInDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        if (processedItems != n) return new int[0]; // Cycle in items

        // 5. Assemble Final Result
        int[] result = new int[n];
        int index = 0;
        for (int g : sortedGroups) {
            for (int item : groupToItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree) {
        Queue<Integer> queue = new LinkedList<>();
        int[] localInDegree = inDegree.clone();
        
        for (int i = 0; i < localInDegree.length; i++) {
            if (localInDegree[i] == 0) queue.offer(i);
        }

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            result.add(curr);
            for (int neighbor : graph.get(curr)) {
                localInDegree[neighbor]--;
                if (localInDegree[neighbor] == 0) queue.offer(neighbor);
            }
        }
        return result;
    }
}