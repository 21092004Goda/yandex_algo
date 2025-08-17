package org.kuro.algo_232_implement_queue_using_stacks;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ImplementQueueUsingStacks232Test {

    private final MyQueue myQueue = new MyQueue();

    @Test
    public void testAssertTrue() {
        myQueue.push(1); // queue is: [1]
        myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)


        Assertions.assertEquals(myQueue.peek(), 1); // return 1
        Assertions.assertEquals(myQueue.pop(), 1); // return 1, queue is [2]
        Assertions.assertFalse(myQueue.empty()); // return false
    }


}
//["MyQueue","push","push","peek","pop","empty"]