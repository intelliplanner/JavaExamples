package InterviewQuestions.GlobalLogic;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Purpose: This program finds all pairs of numbers whose sum equals a target value using the Two Pointer Technique. Owner: Virendra Gupta.
 */
public class FindValuesofSumEquals {

    public static void main(String[] args) {
        int total = 8;// 6  9  ,7
        FindValuesofSumEqualss(total);
//      FindValuesofSumEqualss2(total);
    }

    /**
     * Purpose: Retrieves find valuesof sum equalss data.
     */
    private static void FindValuesofSumEqualss(int total) {
        int[] arr = {9, 2, 3, 7, -1, 6, 3, 1, 4};
//		int[] arr =  {1, 5, 7, -1};
        Arrays.sort(arr);
        int l = arr.length - 1;
        int i = 0;
        while (i < l) {
            //System.out.println(arr[i] + arr[l]);
            if (arr[i] + arr[l] == total) {
                System.out.println(arr[i] + " " + arr[l] + " : " + (arr[i] + arr[l]));
                i++;
                l--;
            } else if (arr[i] + arr[l] < total) {
                i++;
            } else {
                l--;
            }
        }

    }

    private static void FindValuesofSumEqualss2(int total) {
        int[] arr = {9, 2, 3, 7, -1, 6, 3, 1, 4};
        int target = 8;

        IntStream.range(0, arr.length)
                .boxed()
                .flatMap(i ->
                        IntStream.range(i + 1, arr.length)
                                .filter(j -> arr[i] + arr[j] == target)
                                .mapToObj(j -> arr[i] + " + " + arr[j] + " = " + target)
                )
                .forEach(System.out::println);
    }
}
