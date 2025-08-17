package org.kuro.algo_1446_consecutive_characters;

public class Solution {

    public int maxPower(String s) {

        int maxCount = 0;
        int count = 0;
        char prev = s.charAt(0);

        for (char temp : s.toCharArray()) {
            if (temp == prev) {
                count += 1;
            } else {
                prev = temp;
                maxCount = (maxCount > count) ? maxCount : count;
                count = 1;
            }
        }

        return (maxCount > count) ? maxCount : count;
    }
}
