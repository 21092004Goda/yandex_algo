package org.kuro.algo_20_valid_parentheses;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ValidParentheses20Test {

    private final Solution solution = new Solution();

    @Test
    public void testAssertTrue001() {
        String s = "((()))";
        Assertions.assertTrue(solution.isValid(s));
    }

    @Test
    public void testAssertFalse001() {
        String s = "((())";
        Assertions.assertFalse(solution.isValid(s));
    }

    @Test
    public void testAssertFalse002() {
        String s = "((())))";
        Assertions.assertFalse(solution.isValid(s));
    }
}
