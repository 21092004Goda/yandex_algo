package org.kuro.algo_206_reverse_linked_list;

class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode next;
        ListNode current = head;
        ListNode prev = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }
}