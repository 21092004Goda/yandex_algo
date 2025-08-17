package org.kuro.algo_268_missing_number;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MissingNumber268Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        int[] nums = {3, 0, 1};

        Assertions.assertEquals(solution.missingNumber(nums), 2);

    }

    @Test
    void testAssertTrue002() {

        int[] nums = {1, 2, 3};

        Assertions.assertEquals(solution.missingNumber(nums), 0);

    }

    @Test
    void testAssertTrue003() {

        int[] nums = {0, 1, 2, 3};

        Assertions.assertEquals(solution.missingNumber(nums), 4);

    }


}
