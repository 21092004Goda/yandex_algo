package org.kuro.algo_228_summary_ranges;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

public class SummaryRanges228Test {

    private final Solution solution = new Solution();

    @Test
    void testEmptyList() {
        int[] nums = {};
        List<String> expected = Collections.emptyList();
        Assertions.assertEquals(expected, solution.summeryRanges(nums));
    }
}
