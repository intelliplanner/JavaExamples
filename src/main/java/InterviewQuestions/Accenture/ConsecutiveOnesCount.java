package InterviewQuestions.Accenture;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Purpose: Encapsulates consecutive ones count behavior; it solves the represented coding problem. Owner: Virendra Gupta. */
public class ConsecutiveOnesCount {
	/*
	 * Long num = 1100111011 count consecutive one's Output = 3
	 */
	public static void main(String[] args) {
//        removeNullFromList();
//		ConsecutiveOnesCountTest();
//        consecutiveOnesCountNew();
//        consecutiveOnesCount();
        findConsecutiveDigits();
        ptest();
	}

    private static void ptest(){
//            System.out.println("1".repeat(5));  // correct for java 11 and above
        String str = "1100111011";
        int groupCount = 0;
        int count = 0;
        for (char ch : str.toCharArray()) {
            if (ch == '1') {
                count++;
            } else {
                if (count > 0) {
                    groupCount++;

                    System.out.println(
                            "Group " + groupCount +
                                    " : " + new String(new char[count]).replace("\0", "1") +
                                    " Frequency = " + count);

                    count = 0;
                }
            }
        }

        // Handle last group
        if (count > 0) {
            groupCount++;

            System.out.println(
                    "Group " + groupCount +
                            " : " + new String(new char[count]).replace("\0", "1") +
                            " Frequency = " + count);
        }

        System.out.println("Total Groups = " + groupCount);
    }

    public static void removeNullFromList() {
        List<String> str = Arrays.asList("ABC", "EFG", "QWERT", null);
        str.stream().filter(i -> i != null).collect(Collectors.toList()).forEach(System.out::println);
    }
	/** Purpose: Performs the consecutive ones count test operation. */
	private static void ConsecutiveOnesCountTest() {
        {
            Long num = 1100111011l;
            String str = Long.toString(num); // O(1)
            char[] ch = str.toCharArray(); // O(2)

            ArrayList<String> li = new ArrayList<>();
            String st = "";
            for (int i = 0; i < ch.length - 1; i++) {
                if ("1".equalsIgnoreCase(ch[i] + "")) {
                    st += ch[i]; // st =11 // st =111 // st=11
                } else {
                    if (st.length() > 0) { // 11 00 111 ==> 0 111. ; 1 ,1
                        li.add(st); // li = {"11","111"}
                        st = "";
                    }
                }

                if (i == ch.length - 1 && st.contains("1")) {
                    li.add(st);
                }
            }

            li.forEach(System.out::println);

            System.out.println("consicutive one's: " + li.size()); // ? size =

        }
	}


    public static void consecutiveOnesCountNew() {
        String str = "1100111011";

        int count = 0;
        boolean inGroup = false;

        for (char ch : str.toCharArray()) {
            if (ch == '1') {
                if (!inGroup) {
                    count++;
                    inGroup = true;
                }
            } else {
                inGroup = false;
            }
        }

        System.out.println("Consecutive one's groups: " + count);
    }
    private static void findConsecutiveSameNumberCount() {
       Long num = 1104445999655434555l;

    }

    public static void consecutiveOnesCount() {
        String str = "1100111011";
        int groupCount = 0;
        int count = 0;
        for (char ch : str.toCharArray()) {
            if (ch == '1') {
                count++;
            } else {
                if (count > 0) {
                    groupCount++;

//                    System.out.println(  "Group " + groupCount + " : " + "1".repeat(count) + " Frequency = " + count);// correct for java 11 and above

                    System.out.println(  "Group " + groupCount + " : " + count + " Frequency = " + count);
                    count = 0;
                }
            }
        }

        // Handle last group
        if (count > 0) {
            groupCount++;

//            System.out.println(
//                    "Group " + groupCount +
//                            " : " + "1".repeat(count) +
//                            " Frequency = " + count); // correct for java 11 and above
            System.out.println(
                    "Group " + groupCount +
                            " : " + count +
                            " Frequency = " + count);
        }

        System.out.println("Total Groups = " + groupCount);
    }

    public static void findConsecutiveDigits() {

        String str = "11033302222055088599";

        char current = str.charAt(0);
        int count = 1;

        for (int i = 1; i < str.length(); i++) {

            if (str.charAt(i) == current) {
                count++;
            } else {

                System.out.println(current + " -> " + count);

                current = str.charAt(i);
                count = 1;
            }
        }

        // Print last group
        System.out.println(current + " -> " + count);
    }

	/** Purpose: Performs the exmple operation. */
}
