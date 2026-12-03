import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // 1. Build the Adjacency List
        // adj.get(i) contains a list of courses that depend on course i
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // 2. Track in-degrees (number of prerequisites for each course)
        int[] inDegree = new int[numCourses];

        // Populate graph and in-degrees
        // Pair [a, b] means b -> a (must take b before a)
        for (int[] pre : prerequisites) {
            int course = pre[0];
            int prerequisite = pre[1];
            
            adj.get(prerequisite).add(course);
            inDegree[course]++;
        }

        // 3. Initialize Queue with courses that have no prerequisites
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // 4. Perform BFS (Topological Sort)
        int[] order = new int[numCourses];
        int index = 0; // Pointer for the order array

        while (!queue.isEmpty()) {
            int current = queue.poll();
            
            // Add the current course to the result order
            order[index++] = current;

            // Process all courses that depend on the current course
            for (int neighbor : adj.get(current)) {
                inDegree[neighbor]--; // Remove current as a dependency
                
                // If no more prerequisites, it's ready to be taken
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // 5. Check for cycles
        // If we processed all courses, return the order.
        // If index != numCourses, there was a cycle, so return empty array.
        if (index == numCourses) {
            return order;
        } else {
            return new int[0];
        }
    }
}