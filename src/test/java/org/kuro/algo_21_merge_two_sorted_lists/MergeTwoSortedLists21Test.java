package org.kuro.algo_21_merge_two_sorted_lists;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MergeTwoSortedLists21Test {

    public final Solution solution = new Solution();

    @Test
    public void testAssertTrue001() {
        ListNode temp1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode temp2 = new ListNode(1, new ListNode(3, new ListNode(4)));

        ListNode res = solution.mergeTwoLists(temp1, temp2);

        Assertions.assertEquals(res.val, 1);
        Assertions.assertEquals(res.next.val, 1);
        Assertions.assertEquals(res.next.next.val, 2);
        Assertions.assertEquals(res.next.next.next.val, 3);
        Assertions.assertEquals(res.next.next.next.next.val, 4);
        Assertions.assertEquals(res.next.next.next.next.next.val, 4);
    }
}
