package org.kuro.algo_26_remove_duplicates_from_sorted_array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray26Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        int[] nums = {1, 1, 2};

        Assertions.assertEquals(solution.removeDuplicates(nums), 2);
    }

    @Test
    void testAssertTrue002() {

        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int[] expected = {0, 1, 2, 3, 4};

        Assertions.assertEquals(solution.removeDuplicates(nums), 5);

        int[] actual = Arrays.copyOf(nums, 5);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testAssertTrue003() {

        int[] nums = {0, 0, 1, 1, 2, 2};

        int[] expected = {0, 1, 2};

        Assertions.assertEquals(solution.removeDuplicates(nums), 3);

        int[] actual = Arrays.copyOf(nums, 3);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testAssertTrue004() {

        int[] nums = {0, 1, 1};

        int[] expected = {0, 1};

        Assertions.assertEquals(solution.removeDuplicates(nums), 2);

        int[] actual = Arrays.copyOf(nums, 2);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testAssertTrue005() {

        int[] nums = {1, 1};

        int[] expected = {1};

        Assertions.assertEquals(solution.removeDuplicates(nums), 1);

        int[] actual = Arrays.copyOf(nums, 1);

        Assertions.assertArrayEquals(expected, actual);
    }
}
