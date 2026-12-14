import java.util.PriorityQueue;
import java.util.Collections;

class MedianFinder {
    // Max-heap to store the smaller half of the elements
    private PriorityQueue<Integer> smallerHalf;
    // Min-heap to store the larger half of the elements
    private PriorityQueue<Integer> largerHalf;

    public MedianFinder() {
        // Initialize max-heap using Collections.reverseOrder()
        smallerHalf = new PriorityQueue<>(Collections.reverseOrder());
        // Initialize min-heap (default behavior of PriorityQueue)
        largerHalf = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        // Step 1: Always add the new number to the max-heap first
        smallerHalf.offer(num);
        
        // Step 2: Ensure the largest number in the smaller half is <= the smallest number in the larger half
        largerHalf.offer(smallerHalf.poll());
        
        // Step 3: Balance the sizes. We maintain the invariant that smallerHalf can have at most 1 extra element
        if (largerHalf.size() > smallerHalf.size()) {
            smallerHalf.offer(largerHalf.poll());
        }
    }
    
    public double findMedian() {
        // If sizes are unequal, the max-heap has exactly one extra element.
        // So, the median is the top of the max-heap.
        if (smallerHalf.size() > largerHalf.size()) {
            return smallerHalf.peek();
        }
        
        // If sizes are equal, the median is the average of the two middle values.
        return (smallerHalf.peek() + largerHalf.peek()) / 2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */