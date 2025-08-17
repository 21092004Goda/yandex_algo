package org.kuro.algo_88_merge_sorted_array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MergeSortedArray88Test {

    private final Solution solution = new Solution();

    @Test
    public void testAssertTrue001() {

        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        int[] res = {1, 2, 2, 3, 5, 6};

        solution.merge(nums1, 3, nums2, 3);

        Assertions.assertArrayEquals(nums1, res);

    }

    @Test
    public void testAssertTrue002() {

        int[] nums1 = {1, 5, 10, 20, 0, 0};
        int[] nums2 = {2, 15};
        int[] res = {1, 2, 5, 10, 15, 20};

        solution.merge(nums1, 4, nums2, 2);

        Assertions.assertArrayEquals(nums1, res);

    }


    @Test
    public void testAssertTrue003() {

        int[] nums1 = {1, 5, 0, 0, 0, 0};
        int[] nums2 = {2, 15, 20, 25};
        int[] res = {1, 2, 5, 15, 20, 25};

        solution.merge(nums1, 2, nums2, 4);

        Assertions.assertArrayEquals(nums1, res);

    }
}
