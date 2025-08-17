package org.kuro.algo_415_add_strings;

public class Solution {
    public String addStrings(String num1, String num2) {

        StringBuilder result = new StringBuilder();

        int i = num1.length() - 1, j = num2.length() - 1;
        int rest = 0;

        while (i >= 0 || j >= 0 || rest > 0) {

            int str1 = (i >= 0) ? num1.charAt(i--) - '0' : 0;
            int str2 = (j >= 0) ? num2.charAt(j--) - '0' : 0;
            int sum = str1 + str2 + rest;

            result.append(sum % 10);
            rest = sum / 10;
        }

        return result.reverse().toString();
    }
}