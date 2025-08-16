package org.example.java8;

import org.example.lambdafunction.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Example {



//    int add(int x, int y) {
//        log.info(x);
//        log.info(y);
//        return x + y;
//    }
//
//    (x, y) -> x+y;
//
//    int f() {
//        return 3;
//    }
//
//    () -> 3
//
//    void f() {
//        System.out.println("Jaiveer");
//    }
//
//    () - {
//        System.out.println("Jaiveer");
//    }
//
//    (x, y) -> {
//        log.info(x);
//        log.info(y);
//        return x + y;
//    }


//    boolean idOdd(int x) {
//        return x%2==1;
//    }

//    x -> x%2==1


//    [{
//        "name": "DDLJ",
//        "posterLink": "..."
//
//    },
//    {
//        "name": "xxxxxxx",
//        "psoterLink": ""
//    }]
//
//    List<CreateMovieDTO> -> List<Movie>
//
//    List<Movie> movie = new ARralisyt<>();
//
//    for(CreateMovieSto c: movieDtoiList) {
//        Movie movie = Movie.builder.name(c.name()).build();
//        movies.add(movie);
//    }




    public static void main(String[] args) {


       // HashSet
        // LinkedHshSet
        // TreeSet

//        Collection<Integer> integerList = new LinkedList<>();
//
//        final List<Integer> filteredList = integerList.stream()
//                .filter(x -> x%2==1)
//                .collect(Collectors.toUnmodifiableList());
//
////        [1, 2, 3, ,4 ,5 ] -> [2+1, 4+1, 6, 8, 10]
//
//        final List<Integer> outouts = integerList.stream()
//                .map(x -> x*2)
//                .map(x -> x+1)
//                .collect(Collectors.toUnmodifiableList());
//
//
//
        List<List<Integer>> twoDList = new ArrayList<>();
        twoDList.add(List.of(1, 2));
        twoDList.add(List.of(3, 4));

        List<Integer> oneDList = twoDList.stream()
                .flatMap(x ->x.stream())
                .collect(Collectors.toUnmodifiableList());

//        = twoDList.stream()
//                .map(x-> x.stream())
//                .collect(Collectors.toUnmodifiableList());
//

        //reduce

        //-> 0, [1, 2, 3, 4]
        System.out.println(oneDList.stream().reduce(5, Integer::sum));

        System.out.println(oneDList.stream().reduce( Integer::min));


        //Functional Interface
        //1.Predicate<T> -> takes an input and returns a booeean
        //BiPredicate<T, U> -> takes two inout and returns a boolean
        //Consumer<T> -> Takes an inout, but does not return anything
        //BiConsumer <T, U>
        //Supplier<T> -> Only outputs but no input
        //Function<T, R> -> Takes T inout and give R as output
        //BiFunction<U, T, R>
        //UnaryOperator<T> -> takes inpout T and outout T
        //BinaryOperator<T, T> -> takes same data type two inputs and return same data type output
        //Custom Functional Interface

//        List<Employee> employees = new ArrayList<>();
//        for(int i=0;i< employees.size();i++) {
//            EMployee e = employees.get(i);
//        }
//
//        for(employees.iterator().hasNext()) {
//
//        }




       // filter from a collection

    }


    /*

    Predicate is those kind of function which has only boolean output
     */


}
