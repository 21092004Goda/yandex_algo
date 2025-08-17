package org.kuro.algo_101_symmetric_tree;

public class Solution {

    public boolean isSymmetric(TreeNode root) {

        if (root == null) {
            return true;
        } else {
            return loop(root, root);
        }

    }

    private boolean loop(TreeNode left, TreeNode right) {

        if (left == null && right == null) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }

        return (left.val == right.val) && loop(left.left, right.right) && loop(left.right, right.left);
    }
}
