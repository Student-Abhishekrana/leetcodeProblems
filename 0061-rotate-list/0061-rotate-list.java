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
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int total = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            total++;
        }

// . make circle

        k = k % total;
        if (k == 0) {
            return head;
        }
        tail.next = head;
        int newStart = total - k;

        ListNode curr = head;
        for (int i = 0; i < newStart - 1; i++) {
            curr = curr.next;
        }
        ListNode result = curr.next;
        curr.next = null;
        return result;

    }
}