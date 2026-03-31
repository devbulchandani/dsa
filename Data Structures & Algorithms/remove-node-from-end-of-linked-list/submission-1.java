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
        ListNode curr = head;
        int count = 1;
        while(curr.next != null){
            curr = curr.next;
            count++;
        }
        
        curr = null;
        for (int i = 0; i < count - n; i++){
            if (curr == null){
                curr = head;
            } else {
                curr = curr.next;
            }
        }
        if (curr == null) head = head.next;
        else curr.next = curr.next.next;

        return head;
    }
}
