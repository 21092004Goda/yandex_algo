package org.kuro.algo_977_squares_of_a_sorted_array;

public class Solution {
    public int[] sortedSquares(int[] nums) {

        int i = 0;
        int j = nums.length - 1;

        while (j >= 0) {
            if (module(nums[i]) < module(nums[j])) {
                nums[j] = nums[j] * nums[j];
                j--;
            } else {
                int temp = nums[j];
                nums[j] = nums[i] * nums[i];
                nums[i] = temp;
                j--;
            }
        }

        nums[0] = nums[0] * nums[0];

        return nums;
    }

    private int module(int n) {
        if (n < 0) {
            return n * -1;
        }
        return n;
    }
}