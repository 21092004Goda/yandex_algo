package org.kuro.algo_228_summary_ranges;

import java.util.*;

class Solution {
    public List<String> summeryRanges(int[] nums) {
        if (nums.length == 0) {
            return Collections.emptyList();
        }

        List<String> result = new ArrayList<>();

        int start = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1] + 1) {
                result.add(formatRange(start, nums[i - 1]));
                start = nums[i];
            }
        }

        result.add(formatRange(start, nums[nums.length - 1]));
        return result;
    }

    private String formatRange(int start, int end) {
        return start == end ? String.valueOf(start) : start + "->" + end;
    }
}
