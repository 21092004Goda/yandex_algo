package org.kuro.algo_283_move_zeroes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MoveZeroes283Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {
        int[] nums = {0, 1, 0, 3, 12};
        int[] res = {1, 3, 12, 0, 0};
        solution.moveZeroes(nums);
        Assertions.assertArrayEquals(nums, res);
    }

}
