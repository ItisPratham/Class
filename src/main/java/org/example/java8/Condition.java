package org.example.java8;

import java.util.function.BiPredicate;

public class Condition implements BiPredicate<Integer, String> {

    @Override
    public boolean test(Integer i, String s) {
        return s.length() > i;
    }
}
