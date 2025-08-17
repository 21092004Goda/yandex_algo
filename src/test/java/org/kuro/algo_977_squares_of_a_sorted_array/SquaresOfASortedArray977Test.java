package org.kuro.algo_977_squares_of_a_sorted_array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SquaresOfASortedArray977Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        int[] nums = {-4, -1, 0, 3, 10};
        int[] res = {0, 1, 9, 16, 100};

        Assertions.assertArrayEquals(solution.sortedSquares(nums), res);
    }

    @Test
    void testAssertTrue002() {

        int[] nums = {-1};
        int[] res = {1};

        Assertions.assertArrayEquals(solution.sortedSquares(nums), res);
    }

    @Test
    void testAssertTrue003() {

        int[] nums = {-7, -3, 2, 3, 11};
        int[] res = {4, 9, 9, 49, 121};

        Assertions.assertArrayEquals(solution.sortedSquares(nums), res);
    }

    @Test
    void testAssertTrue004() {

        int[] nums = {-5, -3, -2, -1};
        int[] res = {1, 4, 9, 25};

        Assertions.assertArrayEquals(solution.sortedSquares(nums), res);
    }
}
