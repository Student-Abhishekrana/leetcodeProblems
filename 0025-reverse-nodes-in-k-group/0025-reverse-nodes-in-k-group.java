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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null ||k==1){
            return head;
        }

        ListNode temp =head;
        int count =0;

        //check for k-nodes
        while(count <k){
            if(temp==null){
                return head;
            }
            temp=temp.next;
            count++;
        }

        ListNode prevNode =reverseKGroup(temp,count);

        //reverse rest of the LL

        temp =head;
        count=0;

        while(count < k){

            ListNode next =temp.next;
            temp.next =prevNode;
            prevNode =temp;
            temp =next;
            count++;
        }
        return prevNode;       
    }
}