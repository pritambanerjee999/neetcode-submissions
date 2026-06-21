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
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> {
            return a.val - b.val;
        });
        
        for(ListNode list : lists) {
            pq.offer(list);
        }
        ListNode dummyHead = new ListNode(0);
        ListNode dummy = dummyHead;
        while(!pq.isEmpty()) {
            ListNode curr = pq.poll();
            dummy.next = curr;
            dummy = dummy.next;
            if(curr.next != null) {
                curr = curr.next;
                pq.offer(curr);
            }
        }

        return dummyHead.next;

    }
}
