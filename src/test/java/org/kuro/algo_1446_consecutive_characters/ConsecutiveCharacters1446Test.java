package org.kuro.algo_1446_consecutive_characters;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConsecutiveCharacters1446Test {

    private final Solution solution = new Solution();

    @Test
    public void testAssertTrue001() {

        String str = "kkkddddjjjdjjj";

        Assertions.assertEquals(solution.maxPower(str), 4);
    }

    @Test
    public void testAssertTrue002() {

        String str = "kkkd";

        Assertions.assertEquals(solution.maxPower(str), 3);
    }

    @Test
    public void testAssertTrue003() {

        String str = "kddd";

        Assertions.assertEquals(solution.maxPower(str), 3);
    }
}
