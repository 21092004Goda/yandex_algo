package org.kuro.algo_392_is_subsequence;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IsSubsequence392Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        String s = "abc";
        String t = "ahbgdc";

        Assertions.assertTrue(solution.isSubsequence(s, t));

    }

    @Test
    void testAssertTrue002() {

        String s = "ab";
        String t = "ahbgdc";

        Assertions.assertTrue(solution.isSubsequence(s, t));

    }


}
