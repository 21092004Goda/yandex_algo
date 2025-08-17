package org.kuro.algo_206_reverse_linked_list;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseLinkedList206Test {

    private final Solution solution = new Solution();

    @Test
    void testReverseList() {
        ListNode head = new ListNode(5, new ListNode(4, new ListNode(3, new ListNode(2, new ListNode(1)))));

        ListNode tail = solution.reverseList(head);
        Assertions.assertEquals(1, tail.val);
        Assertions.assertEquals(2, tail.next.val);
        Assertions.assertEquals(3, tail.next.next.val);
        Assertions.assertEquals(4, tail.next.next.next.val);
        Assertions.assertEquals(5, tail.next.next.next.next.val);
    }


}
