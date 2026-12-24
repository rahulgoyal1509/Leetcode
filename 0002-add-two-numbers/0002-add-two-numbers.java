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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1 = l1, temp2 = l2;

        ListNode head = new ListNode(-1);
        ListNode curr = head;

        int carry = 0;
        while(temp1 != null || temp2 != null || carry != 0){
            int temp1Val = 0, temp2Val = 0;

            if (temp1 != null) temp1Val = temp1.val;
            if (temp2 != null) temp2Val = temp2.val;

            int val = temp1Val + temp2Val + carry;
            carry = val / 10;
            val = val % 10;

            ListNode newNode = new ListNode(val);
            curr.next = newNode;
            curr = curr.next;

            if (temp1 != null) temp1 = temp1.next;
            if (temp2 != null) temp2 = temp2.next;
        }

        return head.next;
    }
}