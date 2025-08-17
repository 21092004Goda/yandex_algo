package org.kuro.algo_933_number_of_recent_calls;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NumberOfRecentCalls933Test {

    private final RecentCounter recentCounter = new RecentCounter();

    @Test
    void testAcceptTrue001() {
        int temp1 = recentCounter.ping(1);
        int temp2 = recentCounter.ping(100);
        int temp3= recentCounter.ping(3001);
        int temp4 = recentCounter.ping(3002);

        Assertions.assertEquals(1, temp1);
        Assertions.assertEquals(2, temp2);
        Assertions.assertEquals(3, temp3);
        Assertions.assertEquals(3, temp4);
    }

}
