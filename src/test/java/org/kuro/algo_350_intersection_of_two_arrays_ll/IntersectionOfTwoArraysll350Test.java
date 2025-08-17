package org.kuro.algo_350_intersection_of_two_arrays_ll;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IntersectionOfTwoArraysll350Test {

    private final Solution solution = new Solution();


    @Test
    public void testAssertTrue001() {

        int[] temp1 = {1, 2, 2, 1};
        int[] temp2 = {2, 2};

        int[] res = {2, 2};

        int[] inspect = solution.intersect(temp1, temp2);

        Assertions.assertArrayEquals(inspect, res);

    }

}
