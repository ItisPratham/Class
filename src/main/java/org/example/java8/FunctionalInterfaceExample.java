package org.example.java8;

import org.slf4j.Logger;

import java.util.function.*;

public class FunctionalInterfaceExample {


    private static final Logger log = org.slf4j.LoggerFactory.getLogger(FunctionalInterfaceExample.class);

    public static void main(String[] args) {

        Predicate<String> isEvenString = x -> x.length() % 2 == 0;
        Predicate<String> isEvenString1 = new IsEvenString();
        System.out.println(isEvenString.test("xxxx"));
        System.out.println(isEvenString1.test("xxxxx"));

//        f(isEven(x))
//
//        f(isEven)
        BiPredicate<Integer, String> condition = (x, y) -> y.length() > x;
        System.out.println(condition.test(5, "Hello World"));
        BiPredicate<Integer, String> c2 = new Condition();
        System.out.println(c2.test(5, "Hello"));


        Consumer<String> logging = log::info;
        logging.accept("Nidip ");

        BiConsumer<String, Consumer<String>> nameConsumer = Employee::getFullName;

        nameConsumer.accept("Nidip", logging);

        Supplier<Double> randomNumberGenerator = Math::random;
        System.out.println(randomNumberGenerator.get());

        Function<String, Integer> lengthOfFunction = String::length;
        //BiFunction

        TriPredicate<String, String, Integer> triPredicate = (a, b, c) -> a.contains(b) && a.length() == c;



    }


}




/*

Function:

Functional Interface : One interface that has only one abstract method,
 it can have other default methods or static methods


 //higher Order Function -> functions that takes another function as input



 */
