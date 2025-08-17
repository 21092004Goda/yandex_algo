package org.kuro.algo_350_intersection_of_two_arrays_ll;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        if (nums1.length > nums2.length) {
            return intersect(nums2, nums1);
        }

        Map<Integer, Integer> witch = new HashMap<>();
        List<Integer> res = new ArrayList<>();

        for (int temp : nums1) {
            witch.put(temp, witch.getOrDefault(temp, 0) + 1);
        }

        for (int temp : nums2) {
            if (witch.getOrDefault(temp, 0) > 0) {
                res.add(temp);
                witch.put(temp, witch.get(temp) - 1);
            }
        }

        return res.stream().mapToInt(i -> i).toArray();
    }
}


