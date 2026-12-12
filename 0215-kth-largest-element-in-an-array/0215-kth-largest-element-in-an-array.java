import java.util.PriorityQueue;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        // Initialize a Min-Heap to keep track of the k largest elements seen so far.
        // The smallest element among these k will always be at the top (root) of the heap.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Iterate through the array
        for (int num : nums) {
            // Add the current number to the heap
            minHeap.offer(num);

            // If the heap size exceeds k, remove the smallest element.
            // This ensures the heap only ever contains the k largest elements encountered so far.
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // After processing all numbers, the root of the min-heap is the kth largest element.
        return minHeap.peek();
    }
}