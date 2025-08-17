package org.kuro.algo_88_merge_sorted_array;

public class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = nums1.length - 1;
        n--;
        m--;

        while (n >= 0 && m >= 0) {
            if (nums1[m] > nums2[n]) {
                nums1[i] = nums1[m];
                m--;
            } else {
                nums1[i] = nums2[n];
                n--;
            }
            i--;
        }

        if (n >= 0) {
            while (i >= 0) {
                nums1[i] = nums2[n];
                n--;
                i--;
            }
        }
    }
}
