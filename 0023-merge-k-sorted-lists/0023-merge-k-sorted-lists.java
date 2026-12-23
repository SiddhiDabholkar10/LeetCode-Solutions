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
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (ListNode head : lists) {
        while (head != null) {
            minHeap.offer(head.val);
            head = head.next;
        }
    }

    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    while (!minHeap.isEmpty()) {
        curr.next = new ListNode(minHeap.poll()); // smallest remaining value
        curr = curr.next;
    }
    return dummy.next;
    }
}