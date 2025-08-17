package org.kuro.algo_392_is_subsequence;

public class Solution {
    public boolean isSubsequence(String s, String t) {

        int i = 0;

        for (char temp : t.toCharArray()) {
            if (i < s.length()) {
                if (temp == s.charAt(i)) {
                    i++;
                }
            } else {
                return true;
            }
        }

        return i == s.length();
    }
}
