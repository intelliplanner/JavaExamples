package Java8.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamExample2026 {
    public static void main(String[] args) {
        new StreamExample2026().findMaxOccuringIntegerValueFromArray();
    }

    /* Find max occuring integer value from array */
   private void findMaxOccuringIntegerValueFromArray(){
        List<Integer> li = Arrays.asList(12, 67, 45, 12, 65, 65, 45, 78, 12, 65);
        li.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(System.out::println);
     }
}
