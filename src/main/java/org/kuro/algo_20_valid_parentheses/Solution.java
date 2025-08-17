package org.kuro.algo_20_valid_parentheses;

import java.util.LinkedList;
import java.util.List;

public class Solution {
    public boolean isValid(String s) {
        List list = new LinkedList();

        for (char element : s.toCharArray()) {
            switch (element) {
                case ')':
                    if (list.isEmpty()) {
                        return false;
                    }
                    if (!list.getFirst().equals('(')) {
                        return false;
                    }
                    list.removeFirst();
                    break;
                case ']':
                    if (list.isEmpty()) {
                        return false;
                    }
                    if (!list.getFirst().equals('[')) {
                        return false;
                    }
                    list.removeFirst();
                    break;
                case '}':
                    if (list.isEmpty()) {
                        return false;
                    }
                    if (!list.getFirst().equals('{')) {
                        return false;
                    }
                    list.removeFirst();
                    break;
                default:
                    list.addFirst(element);
                    break;
            }
        }

        return list.isEmpty();
    }
}
