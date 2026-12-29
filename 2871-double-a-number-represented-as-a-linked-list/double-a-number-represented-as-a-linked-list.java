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
    public ListNode doubleIt(ListNode head) {
        ListNode temp = new ListNode(0);
        temp.next = head;
        head = temp;

        while (temp != null) {
            int carry = 0;
            if (temp.next != null && temp.next.val >=5) carry = 1;

            temp.val = ((temp.val * 2) % 10) + carry;
            temp = temp.next;
        }

        if (head.val == 0) head = head.next;
        return head;
    }
}