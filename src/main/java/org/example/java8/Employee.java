package org.example.java8;

import java.util.function.Consumer;

public class Employee {

    public static void getFullName(String firstName, Consumer<String> consumer) {
        consumer.accept(firstName ) ;
    }
}
