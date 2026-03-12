package Stream;

import java.util.*;
import java.util.stream.*;

public class StreamAllFunctions {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 5, 4, 9, 11);

        System.out.println("Original List:");
        numbers.forEach(System.out::println);



        System.out.println("\nfilter()  -> even numbers");
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(System.out::println);



        System.out.println("\nmap() -> square of numbers");
        numbers.stream()
               .map(n -> n * n)
               .forEach(System.out::println);



        System.out.println("\ndistinct()");
        numbers.stream()
               .distinct()
               .forEach(System.out::println);



        System.out.println("\nsorted()");
        numbers.stream()
               .sorted()
               .forEach(System.out::println);



        System.out.println("\nlimit(3)");
        numbers.stream()
               .limit(3)
               .forEach(System.out::println);



        System.out.println("\nskip(2)");
        numbers.stream()
               .skip(2)
               .forEach(System.out::println);



        System.out.println("\nreduce() -> sum");
        int sum = numbers.stream()
                         .reduce(0, (a, b) -> a + b);
        System.out.println(sum);



        System.out.println("\ncount()");
        long count = numbers.stream()
                            .count();
        System.out.println(count);



        System.out.println("\nfindFirst()");
        System.out.println(
            numbers.stream().findFirst().orElse(-1)
        );



        System.out.println("\nfindAny()");
        System.out.println(
            numbers.stream().findAny().orElse(-1)
        );



        System.out.println("\nanyMatch() -> > 25");
        System.out.println(
            numbers.stream().anyMatch(n -> n > 25)
        );



        System.out.println("\nallMatch() -> > 0");
        System.out.println(
            numbers.stream().allMatch(n -> n > 0)
        );



        System.out.println("\nnoneMatch() -> < 0");
        System.out.println(
            numbers.stream().noneMatch(n -> n < 0)
        );



        System.out.println("\ncollect() -> List");
        List<Integer> evenList =
            numbers.stream()
                   .filter(n -> n % 2 == 0)
                   .collect(Collectors.toList());
        System.out.println(evenList);



        System.out.println("\nforEach()");
        numbers.stream()
               .forEach(n -> System.out.print(n + " "));
    }
}
