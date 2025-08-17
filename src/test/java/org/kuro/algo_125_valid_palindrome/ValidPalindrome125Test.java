package org.kuro.algo_125_valid_palindrome;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ValidPalindrome125Test {

    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001Palindrome() {
        String s = "A man, a plan, a canal: Panama";
        Assertions.assertTrue(solution.isPalindrome(s));
    }

    @Test
    void testAssertFalse001Palindrome() {
        String s = "race a car";
        Assertions.assertFalse(solution.isPalindrome(s));
    }

    @Test
    void testAssertFalse002Palindrome() {
        String s = "0P";
        Assertions.assertFalse(solution.isPalindrome(s));
    }

    @Test
    void testAssertFalse003Palindrome() {
        String s = "aa";
        Assertions.assertTrue(solution.isPalindrome(s));
    }
}
