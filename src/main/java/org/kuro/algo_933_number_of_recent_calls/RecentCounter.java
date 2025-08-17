package org.kuro.algo_933_number_of_recent_calls;

import java.util.LinkedList;
import java.util.List;

class RecentCounter {

    private List<Integer> temp;
    private int size;


    public RecentCounter() {
        temp = new LinkedList<>();
        size = 0;
    }

    public int ping(int t) {
        int limit = t - 3000;
        temp.addLast(t);
        size++;

        int counter = 0;
        for (int element : temp) {
            if (element < limit) {
                counter++;
                continue;
            }
            else {
                break;
            }
        }

        return size - counter;
    }
}