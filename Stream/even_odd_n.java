package Stream;

import java.util.Arrays;
import java.util.List;

public class even_odd_n {
    public static void main(String[] args) {

        List<Integer> li = Arrays.asList(10, 20, 30, 5, 4, 9, 11);

        li.stream()
          .filter(x -> x % 2 == 0)
          .filter(x -> x > 10)
          .forEach(System.out::println);

    }
}
