package org.kuro.algo_268_missing_number;

import java.util.Arrays;

public class Solution {

    public int missingNumber(int[] nums) {

        int n = nums.length + 1;
        int res = ((((1 + n) * n) / 2)) - Arrays.stream(nums).sum();

        return (res > 0) ? res - n : 0;
    }
}
