package org.example.java8;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorExample {

    //Collect

    public static void main(String[] args) {
        List<String> names = List.of("Pratham", "J", "N");

        Set<String> set = names.stream().collect(Collectors.toSet());


        //mapping and transformation

        List<Integer> lengths = names.stream()
                .collect(Collectors.mapping(String::length, Collectors.toList()));

        List<String> shortNames = names.stream()
                        .collect(Collectors.filtering(s-> s.length()==1, Collectors.toList()));

        System.out.println(lengths);
        System.out.println(shortNames);

        // Grouping & Partitioning

        Map<Integer, List<String>> groups = names.stream()
                .collect(Collectors.groupingBy(String::length, mapping()));

        Map<Boolean, List<String>> partitions = names.stream()
                .collect(Collectors.partitioningBy(s -> s.length()%2==0));

        String joined = String.join("", names);



    }


}
