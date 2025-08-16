package org.example.java8;

public interface Order {

    void order();
    default void printOrder() {
        System.out.println("print");
    }

}
//
//service -> service(user service) GET USER
//
//    -> 2xx
//    -> 404
