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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] result = new ListNode[k];
        if (head == null) return result;

        ListNode temp = head;
        int size = 0;
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        int len = size/k;
        int strtN = size - (len * k);
        temp = head;

        for (int i = 0; i < strtN; i++) {
            temp = insertList(result, temp, i, len+1);
        }
        for (int i = strtN; temp != null; i++) {
            temp = insertList(result, temp, i, len);
        }

        return result;
    }

    private ListNode insertList(ListNode[] arr, ListNode head, int i, int size) {
        arr[i] = head;
        for (int j = 1; j < size; j++) {
            head = head.next;
        }
        ListNode temp = head.next;
        head.next = null;
        return temp;
    }
}