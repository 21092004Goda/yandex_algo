package org.kuro.algo_1_two_sum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class TwoSum1Test {

    public final Solution solution = new Solution();

    @Test
    public void testAssert001() {
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] res = {0, 1};

        int[] temp = solution.twoSum(nums, target);
        Arrays.sort(temp);

        Assertions.assertArrayEquals(temp, res);
    }

    @Test
    public void testAssert002() {
        int[] nums = {3,2,4};
        int target = 6;
        int[] res = {1, 2};

        int[] temp = solution.twoSum(nums, target);
        Arrays.sort(temp);

        Assertions.assertArrayEquals(temp, res);
    }

    @Test
    public void testAssert003() {
        int[] nums = {3,3};
        int target = 6;
        int[] res = {0, 1};

        int[] temp = solution.twoSum(nums, target);
        Arrays.sort(temp);

        Assertions.assertArrayEquals(temp, res);
    }
/*
Example 2:

Input: nums = [3,2,4], target = 6
Output: [1,2]
Example 3:

Input: nums = [3,3], target = 6
Output: [0,1]
 */
}
