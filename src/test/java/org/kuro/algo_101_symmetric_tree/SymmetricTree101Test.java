package org.kuro.algo_101_symmetric_tree;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SymmetricTree101Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {
        TreeNode test = new TreeNode(6, new TreeNode(5), new TreeNode(5));

        Assertions.assertTrue(solution.isSymmetric(test));
    }

    @Test
    void testAssertTrue002() {
        TreeNode test = new TreeNode(
                6
                , new TreeNode(
                        5
                        , new TreeNode(4)
                        , new TreeNode(4)
                )
                , new TreeNode(
                        5
                        , new TreeNode(4)
                        , new TreeNode(4)
                )
        );

        Assertions.assertTrue(solution.isSymmetric(test));
    }

    @Test
    void testAssertFalse001() {
        TreeNode test = new TreeNode(
                6
                , new TreeNode(
                        5
                        , new TreeNode(4)
                        , null
                )
                , new TreeNode(
                        5
                        , new TreeNode(4)
                        , new TreeNode(4)
                )
        );

        Assertions.assertFalse(solution.isSymmetric(test));
    }

    @Test
    void testAssertFalse002() {
        TreeNode test = new TreeNode(
                2
                , new TreeNode(
                5
                , new TreeNode(4)
                , new TreeNode(4)
        )
                , new TreeNode(
                5
                , new TreeNode(4, new TreeNode(1), new TreeNode(1))
                , new TreeNode(4)
        )
        );

        Assertions.assertFalse(solution.isSymmetric(test));
    }

}
