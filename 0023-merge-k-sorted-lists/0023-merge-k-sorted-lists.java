/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

import java.util.PriorityQueue;

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        // Min heap: the node with the smallest value comes first.
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // Add the first node of each non-empty list.
        for (ListNode node : lists) {
            if (node != null) {
                minHeap.offer(node);
            }
        }

        // Dummy node simplifies building the merged list.
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        // Process nodes in ascending order.
        while (!minHeap.isEmpty()) {

            // Extract the smallest available node.
            ListNode smallest = minHeap.poll();

            // Append it to the merged linked list.
            tail.next = smallest;
            tail = smallest;

            // Add the next node from the same list, if present.
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }
        }

        // The actual result starts after the dummy node.
        return dummy.next;
    }
}
