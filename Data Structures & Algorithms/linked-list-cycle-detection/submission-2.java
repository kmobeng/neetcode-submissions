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
    public boolean hasCycle(ListNode head) {
        ListNode sp = head;
        ListNode fp = head;

        while(head != null){
            if(fp.next.next == null || sp.next == null){
                return false;
            }
            
            sp = sp.next;
            fp = fp.next.next;

            if(sp.val == fp.val){
                return true;
            }
        }
        return false;
    }
}
