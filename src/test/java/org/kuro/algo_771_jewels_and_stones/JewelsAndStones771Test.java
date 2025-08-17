package org.kuro.algo_771_jewels_and_stones;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class JewelsAndStones771Test {

    private final Solution solution = new Solution();

    @Test
    public void testAssertTrue001() {
        String jewels = "aA";
        String stones = "aAAbbbb";

        Assertions.assertEquals(solution.numJewelsInStones(jewels, stones), 3);
    }

    @Test
    public void testAssertTrue002() {
        String jewels = "Z";
        String stones = "ZZ";

        Assertions.assertEquals(solution.numJewelsInStones(jewels, stones), 2);
    }

}
