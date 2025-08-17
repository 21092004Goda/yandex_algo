package org.kuro.algo_167_two_sum_ll_input_array_is_sorted;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TwoSumllInputArrayIsSorted167Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        int[] nums = {2, 7, 11, 15};
        int[] res = {1, 2};

        Assertions.assertArrayEquals(solution.twoSum(nums, 9), res);
    }


}
