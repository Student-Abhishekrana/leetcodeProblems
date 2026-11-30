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
    public ListNode partition(ListNode head, int x) {
        ListNode left = new ListNode(0);
        ListNode leftPointer = left;

        ListNode right = new ListNode(0);
        ListNode rightPointer = right;

        ListNode curr = head;

        while (curr != null) {
            if (curr.val < x) {
                leftPointer.next = curr;
                leftPointer = leftPointer.next;
            } else {
                rightPointer.next = curr;
                rightPointer = rightPointer.next;
            }
            curr = curr.next;
        }
        rightPointer.next =null;
        leftPointer.next = right.next;
        return left.next;
    }
}