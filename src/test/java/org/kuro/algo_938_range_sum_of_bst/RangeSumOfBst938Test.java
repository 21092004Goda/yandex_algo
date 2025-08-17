package org.kuro.algo_938_range_sum_of_bst;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RangeSumOfBst938Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        TreeNode tree = new TreeNode(
                10,
                new TreeNode(
                        5,
                        new TreeNode(3),
                        new TreeNode(7)
                ),
                new TreeNode(
                        15,
                        null,
                        new TreeNode(18)
                )
        );

        Assertions.assertEquals(solution.rangeSumBST(tree, 7, 15), 32);
    }




}
