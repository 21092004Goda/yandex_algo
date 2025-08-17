package org.kuro.algo_167_two_sum_ll_input_array_is_sorted;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public int[] twoSum(int[] numbers, int target) {

        Map<Integer, Integer> nums = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {

            if (nums.isEmpty()) {
                nums.put(target - numbers[i], i);
            } else {
                if (nums.containsKey(numbers[i])) {
                    return new int[] {nums.get(numbers[i]) + 1, i + 1};
                } else {
                    nums.put(target - numbers[i], i);
                }
            }
        }

        return new int[] {0, 0};
    }
}