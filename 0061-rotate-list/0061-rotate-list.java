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

        if (head == null || head.next == null || k == 0)
            return head;

        ListNode temp = head;

        int count = 1;

        while (temp.next != null) {
            count++;
            temp = temp.next;
        }

        k = k % count;

        if (k == 0)
            return head;

        ListNode tail = temp;
        tail.next = head;

        temp = head;
        int cnt = 1;

        while (cnt < count - k) {
            temp = temp.next;
            cnt++;
        }

        ListNode newHead = temp.next;
        temp.next = null;

        return newHead;
    }
}