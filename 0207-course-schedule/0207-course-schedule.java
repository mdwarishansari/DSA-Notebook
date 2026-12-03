import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // 1. Build the graph using Adjacency List
        // adj.get(i) will contain a list of courses that depend on course i
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // 2. Create an array to track in-degrees (number of prerequisites)
        int[] inDegree = new int[numCourses];

        // Populate the graph and calculate in-degrees
        // Pair [a, b] means you must take b before a: b -> a
        for (int[] pre : prerequisites) {
            int course = pre[0];
            int prerequisite = pre[1];

            // Add edge: prerequisite -> course
            adj.get(prerequisite).add(course);
            
            // Course 'a' gains one more prerequisite
            inDegree[course]++;
        }

        // 3. Initialize Queue with all courses having 0 prerequisites
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // 4. Perform BFS (Topological Sort)
        int coursesCompleted = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            coursesCompleted++;

            // Iterate through all courses that depended on 'current'
            for (int neighbor : adj.get(current)) {
                // "Take" the current course, so remove it as a dependency for the neighbor
                inDegree[neighbor]--;

                // If the neighbor now has 0 prerequisites, it's ready to be taken
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // 5. If we completed all courses, there is no cycle
        return coursesCompleted == numCourses;
    }
}