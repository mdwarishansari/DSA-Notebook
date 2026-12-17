class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        int k = nums.size();

        /*
         * Min-heap storing:
         *   [value, listIndex, elementIndex]
         *
         * The heap always contains the current pointer from each of the k lists.
         * The smallest value is at the top, and we maintain the largest value
         * among all current pointers separately as `maxVal`.
         */
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int maxVal = Integer.MIN_VALUE;

        // Initialize the heap with the first element of every list.
        for (int i = 0; i < k; i++) {
            int firstVal = nums.get(i).get(0);
            minHeap.offer(new int[]{firstVal, i, 0});
            maxVal = Math.max(maxVal, firstVal);
        }

        // Initialize best range using the initial window.
        int bestStart = minHeap.peek()[0];
        int bestEnd = maxVal;

        /*
         * Expand the window by repeatedly removing the minimum element
         * and advancing the pointer in that same list.
         *
         * Every valid window must contain one element from each of the k lists,
         * so the heap must always have exactly k elements.
         */
        while (minHeap.size() == k) {
            int[] current = minHeap.poll();
            int minVal = current[0];
            int listIdx = current[1];
            int elemIdx = current[2];

            // Check if the current window [minVal, maxVal] is better.
            int currentRange = maxVal - minVal;
            int bestRange = bestEnd - bestStart;
            if (currentRange < bestRange ||
                (currentRange == bestRange && minVal < bestStart)) {
                bestStart = minVal;
                bestEnd = maxVal;
            }

            // Try to advance the pointer in the list that had the minimum value.
            int nextElemIdx = elemIdx + 1;
            if (nextElemIdx < nums.get(listIdx).size()) {
                int nextVal = nums.get(listIdx).get(nextElemIdx);
                minHeap.offer(new int[]{nextVal, listIdx, nextElemIdx});
                maxVal = Math.max(maxVal, nextVal);
            } else {
                // This list is exhausted; no further window can include all k lists.
                break;
            }
        }

        return new int[]{bestStart, bestEnd};
    }
}