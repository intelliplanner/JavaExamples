package Java8.Stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamExample2026 {
    public static void main(String[] args) {
//        findMaxOccuringIntegerValueFromArray();
//        findSecondHighestOccuringIntegerValueFromArray();
        test();
    }

    private static void findSecondHighestOccuringIntegerValueFromArray() {
        List<Integer> li = Arrays.asList(12, 67, 45, 12, 65, 65, 45, 78, 12, 65);
        Map<Integer, Long> freqMap = li.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        System.out.println(" Frequency occurring integer value: " + freqMap);
        freqMap.entrySet().stream()
                .sorted((e1, e2) ->
                        Long.compare(
                                e2.getValue(),
                                e1.getValue()))
                .skip(1)
                .findFirst()
                .ifPresent(System.out::println);
    }

    /* Find max occuring integer value from array */
   private static void findMaxOccuringIntegerValueFromArray(){
        List<Integer> li = Arrays.asList(12, 67, 45, 12, 65, 65, 45, 78, 12, 65);
        li.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(System.out::println);


     }

     public static void test(){
//         List<Integer> li = Arrays.asList(12, 67, 45, 12, 65, 65, 45, 78, 12, 65);
//         List<Integer> li2 = Arrays.asList(2, 7, 5, 21, 15, 25, 41, 81, 20, 50);
//         li = Stream.concat(li.stream(),li2.stream()).distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//
//         li.forEach(s->System.out.print(s+" "));
               // .forEach(System.out::print);

         List<Integer> l3 = Arrays.asList(12, 67, 45, 12, 65 , 47, 78, 12, 65);
         Map<Integer,Long> mapList = l3.stream().collect(Collectors.groupingBy(Integer::intValue, Collectors.counting()));

         mapList.entrySet().forEach(s->System.out.println(s.getKey()+" "+s.getValue()));

         mapList =   mapList.entrySet()
                 .stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).skip(1).limit(1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

             mapList.entrySet().forEach(s->System.out.println(s.getKey()+" "+s.getValue()));
     }



}
