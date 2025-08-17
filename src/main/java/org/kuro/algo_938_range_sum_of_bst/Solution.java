package org.kuro.algo_938_range_sum_of_bst;

public class Solution {

    public int rangeSumBST(TreeNode root, int low, int high) {

        int count = 0;

        if (root != null){
            if (root.val < high) {
                count += rangeSumBST(root.right, low, high);
            }
            if (root.val > low) {
                count += rangeSumBST(root.left, low, high);
            }
            if (root.val <= high && low <= root.val) {
                count += root.val;
            }
        }

        return count;
    }
}