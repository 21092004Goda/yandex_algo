package org.kuro.algo_557_reverse_words_in_a_string_lll;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseWordsInAStringlll557Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        String str = "Let's take LeetCode contest";
        String res = "s'teL ekat edoCteeL tsetnoc";

        Assertions.assertEquals(solution.reverseWords(str), res);
    }

    @Test
    void testAssertTrue002() {

        String str = "contest";
        String res = "tsetnoc";

        Assertions.assertEquals(solution.reverseWords(str), res);
    }

}
