package InterviewQuestions.TCS;

import java.util.*;

class Results {
    String setName;
    String[] cards;
}

public class PlayingCardProblem_new {

    public static void main(String[] args) {

        String[] fullHouse = {"2S", "2D", "2C", "3D", "3H"};

        String[] flush ={"2S", "3S", "4S", "5S", "6S"};

        String[] straight ={"5H", "6D", "7S", "8C", "9H"};

        String[] singleCard ={"2H", "4H", "7C", "9D", "10S", "KS"};

        String[] pairCard ={"2H", "2D", "7C", "9D", "10S", "KS"};

        String[] threeOfAKind ={"2H", "2D", "2C", "9D", "10S", "KS"};

        printResult("Full House",fullHouse,solution(fullHouse));

        printResult("Flush",flush,solution(flush));

        printResult("Straight",straight,solution(straight));

        printResult("High Card",singleCard,solution(singleCard));

        printResult("Pair",pairCard,solution(pairCard));

        printResult("Three Of A Kind",threeOfAKind,solution(threeOfAKind));
    }
    private static void printResult(String testCaseName,
                                    String[] inputCards,
                                    Result result) {

        System.out.println("\n================================================");
        Map<String, Integer> rankCount = buildRankCount(inputCards);
        Map<Character, List<String>> suitMap = buildSuitMap(inputCards);
        System.out.println("Input     : " + Arrays.toString(inputCards));
        System.out.println("Test Case : " + testCaseName);
        System.out.println("Rank Count: " + rankCount);
        System.out.println("Suit Map: " + suitMap);
        System.out.println("Hand Type : " + result.setName);
        System.out.println("Matched   : " + Arrays.toString(result.cards));
        System.out.println("================================================");
    }

    public static Result solution(String[] cards) {

        Map<String, Integer> rankCount = buildRankCount(cards);
        Map<Character, List<String>> suitMap = buildSuitMap(cards);

        if (isFullHouse(rankCount)) {
            return createResult("Full House", cards);
        }

        Result flush = getFlush(suitMap);
        if (flush != null) {
            return flush;
        }

        Result straight = getStraight(cards);
        if (straight != null) {
            return straight;
        }

        Result threeKind = getThreeOfAKind(cards, rankCount);
        if (threeKind != null) {
            return threeKind;
        }

        Result pair = getPair(cards, rankCount);
        if (pair != null) {
            return pair;
        }

        return getHighCard(cards);
    }

    private static Result getStraight(String[] cards) {
        Set<Integer> rankValues = new TreeSet<>();
        for (String card : cards) {
            String rank = card.substring(0, card.length() - 1);
            rankValues.add(getRankValue(rank));
        }

        List<Integer> sortedRanks = new ArrayList<>(rankValues);

        for (int i = 0; i <= sortedRanks.size() - 5; i++) {

            boolean straightFound = true;

            for (int j = 1; j < 5; j++) {
                if (sortedRanks.get(i + j) != sortedRanks.get(i) + j) {
                    straightFound = false;
                    break;
                }
            }

            if (straightFound) {

                List<String> straightCards = new ArrayList<>();

                for (String card : cards) {
                    int rankValue = getRankValue(card.substring(0, card.length() - 1));

                    if (rankValue >= sortedRanks.get(i)
                            && rankValue <= sortedRanks.get(i) + 4) {
                        straightCards.add(card);
                    }
                }

                return createResult(
                        "Straight",
                        straightCards.toArray(new String[0]));
            }
        }

        return null;
    }

    private static Map<String, Integer> buildRankCount(String[] cards) {

        Map<String, Integer> rankCount = new HashMap<>();

        for (String card : cards) {

            String rank = card.substring(0, card.length() - 1);

            rankCount.put(rank,
                    rankCount.getOrDefault(rank, 0) + 1);
        }

        return rankCount;
    }
    private static Map<Character, List<String>> buildSuitMap(String[] cards) {

        Map<Character, List<String>> suitMap = new HashMap<>();

        for (String card : cards) {

            char suit = card.charAt(card.length() - 1);

            suitMap
                    .computeIfAbsent(suit, k -> new ArrayList<>())
                    .add(card);
        }

        return suitMap;
    }
    private static int getRankValue(String rank) {

        switch (rank) {
            case "A":
                return 14;
            case "K":
                return 13;
            case "Q":
                return 12;
            case "J":
                return 11;
            default:
                return Integer.parseInt(rank);
        }
    }


    private static boolean isFullHouse(Map<String, Integer> rankCount) {

        boolean hasThree = false;
        boolean hasPair = false;

        for (Integer count : rankCount.values()) {

            if (count == 3) {
                hasThree = true;
            } else if (count == 2) {
                hasPair = true;
            }
        }

        return hasThree && hasPair;
    }

    private static Result getFlush(
            Map<Character, List<String>> suitMap) {

        for (List<String> cards : suitMap.values()) {

            if (cards.size() >= 5) {
                return createResult(
                        "Flush",
                        cards.toArray(new String[0]));
            }
        }

        return null;
    }
    private static Result getThreeOfAKind(
            String[] cards,
            Map<String, Integer> rankCount) {

        for (Map.Entry<String, Integer> entry
                : rankCount.entrySet()) {

            if (entry.getValue() == 3) {

                List<String> resultCards =
                        new ArrayList<>();

                for (String card : cards) {

                    String rank =
                            card.substring(0,
                                    card.length() - 1);

                    if (rank.equals(entry.getKey())) {
                        resultCards.add(card);
                    }
                }

                return createResult(
                        "Three Of A Kind",
                        resultCards.toArray(new String[0]));
            }
        }

        return null;
    }
    private static Result getPair(
            String[] cards,
            Map<String, Integer> rankCount) {

        for (Map.Entry<String, Integer> entry
                : rankCount.entrySet()) {

            if (entry.getValue() == 2) {

                List<String> resultCards =
                        new ArrayList<>();

                for (String card : cards) {

                    String rank =
                            card.substring(0,
                                    card.length() - 1);

                    if (rank.equals(entry.getKey())) {
                        resultCards.add(card);
                    }
                }

                return createResult(
                        "Pair",
                        resultCards.toArray(new String[0]));
            }
        }

        return null;
    }

    private static Result getSingleHighCard(String[] cards) {

        String highestCard = null;
        int highestRank = Integer.MIN_VALUE;

        for (String card : cards) {

            String rank =
                    card.substring(0,
                            card.length() - 1);

            int value = getRankValue(rank);

            if (value > highestRank) {
                highestRank = value;
                highestCard = card;
            }
        }

        return createResult(
                "High Card",
                new String[]{highestCard});
    }


    private static Result getHighCard(String[] cards) {

        String highestCard = null;
        int highestRank = Integer.MIN_VALUE;

        for (String card : cards) {

            String rank =
                    card.substring(0,
                            card.length() - 1);

            int value = getRankValue(rank);

            if (value > highestRank) {
                highestRank = value;
                highestCard = card;
            }
        }

        return createResult(
                "High Card",
                new String[]{highestCard});
    }
    private static Result createResult(String setName, String[] cards) {
        Result result = new Result();
        result.setName = setName;
        result.cards = cards;
        return result;
    }
}
