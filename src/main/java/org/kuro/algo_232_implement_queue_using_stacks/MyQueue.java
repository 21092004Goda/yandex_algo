package org.kuro.algo_232_implement_queue_using_stacks;


import java.util.LinkedList;
import java.util.List;

public class MyQueue {

    private List<Integer> queue;

    public MyQueue() {
        queue = new LinkedList<>();
    }

    public void push(int x) {
        queue.addFirst(x);
    }

    public int pop() {
        return queue.removeLast();
    }

    public int peek() {
        return queue.getLast();
    }

    public boolean empty() {
        return queue.isEmpty();
    }

}
