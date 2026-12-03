package Java8.Stream;

import java.awt.*;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Stream;

public class FunctionInterface_BuildInFunctionTest {

    public static void main(String[] args) {
        // Test code for FunctionInterface_BuildInFunction
//        predicateFunction();
//        functionTest();
//        bifunctionTest();

          consumerFunctionTest();
//            supplierFunctionTest();
    }

    private static void supplierFunctionTest() {

        Supplier<String> sup = () -> "Hello word";
       System.out.println(sup.get());
    }

    private static void consumerFunctionTest() {
//        Consumer<String> cons = str -> System.out.println("Hello " + str);
//        cons.accept("Virendra");

//        and

        List<String> names = Arrays.asList("Virendra", "Gupta", "Java8");
        Consumer<String> cons1 = System.out::println;
        names.forEach(cons1);
    }

    private static void bifunctionTest() {
        BiFunction<Integer,Integer,Integer> add = (a,b) -> a+b;
        System.out.println("Addition: " + add.apply(10,20));
    }

    private static void functionTest() {
        Function<Integer,Integer> sq = n -> n*n;
        System.out.println("Square:" +sq.apply(10));

        // and

        Function<String,Integer> sq1 = str -> str.length();
        System.out.println("Length:" +sq1.apply("Virendra"));

    }



    private static void predicateFunction() {
        Predicate<Integer> isEven = n -> n%2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4)); //
    }


}
