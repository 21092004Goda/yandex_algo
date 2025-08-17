package org.kuro.algo_1_two_sum;


import java.util.HashMap;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> arraySum = new HashMap<>();

        arraySum.put(target - nums[0], 0);

        for (int i = 1; i < nums.length; i++) {
            if (arraySum.containsKey(nums[i])) {
                return new int[] {i, arraySum.get(nums[i])};
            }
            else {
                arraySum.put(target - nums[i], i);
            }
        }

        return new int[] {0, 0};
    }
}
