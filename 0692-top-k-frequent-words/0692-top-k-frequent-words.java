import java.util.*;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        // Step 1: Count the frequency of each word using a HashMap.
        Map<String, Integer> countMap = new HashMap<>();
        for (String word : words) {
            countMap.put(word, countMap.getOrDefault(word, 0) + 1);
        }

        // Step 2: Create a Min-Heap (PriorityQueue) to keep track of the top k frequent words.
        // The comparator needs to sort based on two conditions:
        // 1. Higher frequency comes first.
        // 2. If frequencies are equal, lexicographically smaller word comes first.
        // 
        // Since this is a MIN-HEAP, the "worst" element according to our sorting rules 
        // will be at the top (root) so it can be easily removed when size exceeds k.
        PriorityQueue<String> heap = new PriorityQueue<>((w1, w2) -> {
            int freq1 = countMap.get(w1);
            int freq2 = countMap.get(w2);
            
            if (freq1 != freq2) {
                // Sort by frequency in ascending order (lowest freq at the top)
                return freq1 - freq2; 
            } else {
                // If frequencies are equal, sort by lexicographical order in reverse 
                // (larger word at the top) so that smaller words stay in the heap.
                return w2.compareTo(w1); 
            }
        });

        // Iterate through the unique words and add them to the heap
        for (String word : countMap.keySet()) {
            heap.offer(word);
            // If the heap size exceeds k, remove the "worst" element (the root)
            if (heap.size() > k) {
                heap.poll(); 
            }
        }

        // Step 3: Extract elements from the heap
        List<String> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            result.add(heap.poll());
        }

        // The heap pops elements from lowest frequency to highest (and reverse lexicographical for ties).
        // We need to reverse the list to get the required order (highest to lowest).
        Collections.reverse(result);

        return result;
    }
}