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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode i = list1;
        ListNode j = list2; 
        ListNode result = null;;
        ListNode curr = null;
        while (i != null && j!= null){
            if (i.val <= j.val){
                if (result == null){
                    result = new ListNode(i.val);
                    curr = result;
                    i = i.next;
                } else {
                    curr.next = i;
                    i = i.next;
                    curr = curr.next;
                }
            } else {
                if (result == null){
                    result = new ListNode(j.val);
                    curr = result;
                    j = j.next;
                } else {
                    curr.next = j;
                    j = j.next;
                    curr = curr.next;
                }
            }
        }

        while (i != null){
            if (result == null){
                    result = new ListNode(i.val);
                    curr = result;
                    i = i.next;
                } else {
                    curr.next = i;
                    i = i.next;
                    curr = curr.next;
                }
        }

        while (j != null){
            if (result == null){
                    result = new ListNode(j.val);
                    curr = result;
                    j = j.next;
                } else {
                    curr.next = j;
                    j = j.next;
                    curr = curr.next;
                }
        }
        return result;
    }
}