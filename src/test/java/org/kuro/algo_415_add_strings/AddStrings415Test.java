package org.kuro.algo_415_add_strings;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddStrings415Test {
    private final Solution solution = new Solution();

    @Test
    void testAssertTrue001() {

        String str1 = "55";
        String str2 = "54";
        String res = "109";

        Assertions.assertEquals(solution.addStrings(str1, str2), res);

    }
}
