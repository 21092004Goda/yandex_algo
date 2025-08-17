package org.kuro.algo_557_reverse_words_in_a_string_lll;

public class Solution {
    public String reverseWords(String s) {

        int i = 0;
        int j = 0;
        int flag;
        char[] str = s.toCharArray();

        while (i < str.length || j < str.length + 1) {
            if (j == str.length || str[j] == ' ') {
                flag = j + 1;
                j--;
                while (i < j) {
                    char temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                    j--;
                    i++;
                }
                i = flag;
                j = flag;
            } else {
                j++;
            }
        }

        return String.valueOf(str);
    }
}