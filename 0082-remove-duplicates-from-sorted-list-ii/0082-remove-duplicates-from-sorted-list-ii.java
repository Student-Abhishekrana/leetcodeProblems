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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return head;
        }

        ListNode result = new ListNode(0);
        ListNode slow = result;
        ListNode fast = head;

        while (fast != null) {
            if (fast.next != null && fast.val == fast.next.val) {

                while (fast.next != null && fast.val == fast.next.val) {
                    fast = fast.next;
                }
                slow.next = fast.next;
            } else {
                slow.next = fast;
                slow = slow.next;
            }
            fast =fast.next;

        }
        return result.next;
    }
}