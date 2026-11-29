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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        if (head == null) {
            return head;
        }

        int totallength = 1;
        ListNode curr = head;

        while (curr != null) {
            curr = curr.next;
            totallength++;
        }

        int nth = totallength - n;
        ListNode result = new ListNode(0, head);
        ListNode temp = result;


        for (int i = 0; i < nth-1; i++) {

            temp =temp.next;

        }

        temp.next =temp.next.next;

        return result.next;

    }
}