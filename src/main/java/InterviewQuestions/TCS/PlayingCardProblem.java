package InterviewQuestions.TCS;

import java.util.*;

class Result {
    String setName;
    String[] cards;
}

public class PlayingCardProblem {

    public static void main(String[] args) {



        String[] fullHouse = new String[]{"2S", "2D", "2C", "3D", "3E"};
        Result fullHouseResult = solution(fullHouse);

        System.out.println("Set Name: " + fullHouseResult.setName);
        System.out.println("Cards: " + Arrays.toString(fullHouseResult.cards));

        String[] flush =new String[]{"2S", "3S", "4S", "5S", "6S"};
        Result flushResult = solution(flush);

        System.out.println("Set Name: " + flushResult.setName);
        System.out.println("Cards: " + Arrays.toString(flushResult.cards));


        String[] straight =new String[]{"5H", "6D", "7S", "8C", "9H"};
        Result straightResult = solution(straight);

        System.out.println("Set Name: " + straightResult.setName);
        System.out.println("Cards: " + Arrays.toString(straightResult.cards));


        String[] singleCard =new String[]{"2H", "4H", "7C", "9D", "10", "KS"};
        Result singleCardResult = solution(singleCard);

        System.out.println("Set Name: " + singleCardResult.setName);
        System.out.println("Cards: " + Arrays.toString(singleCardResult.cards));


        String[] pairCard =new String[]{"2H", "2D", "7C", "9D", "10", "KS"};
        Result pairCardResult = solution(pairCard);

        System.out.println("Set Name: " + pairCardResult.setName);
        System.out.println("Cards: " + Arrays.toString(pairCardResult.cards));


        String[] threeOfAKind =new String[]{"2H", "2D", "2C", "9D", "10", "KS"};
        Result threeOfAKindResult = solution(threeOfAKind);

        System.out.println("Set Name: " + threeOfAKindResult.setName);
        System.out.println("Cards: " + Arrays.toString(threeOfAKindResult.cards));


    }
    public static Result solution(String[] cards){
        System.out.println("======================Start=========================");
        Map<String, Integer> rankCount = new HashMap<>();

        Map<Character, List<String>> suitMap = new HashMap<>();



        for(String card : cards){
            String rank = card.substring(0,card.length()-1);
            char suit = card.charAt(card.length()-1);

            rankCount.put(rank,rankCount.getOrDefault(rank,0)+1);
            suitMap.computeIfAbsent(suit,k -> new ArrayList<>()).add(card);

        }

        System.out.println("Rank Count: " + rankCount);
        System.out.println("Suit Map: " + suitMap);

        // check full house
        boolean hasThree = false;
        boolean hasPair  = false;

        for(Integer count : rankCount.values()){
            if (count >= 3){
                hasThree = true;
            } else if (count >= 2){
                hasPair = true;
            }

        }
        if (hasThree && hasPair){
            Result result = new Result();
            result.setName = "Full House";
            result.cards = cards;
            return result;
        }

        // check flush
        for(List<String> suitCards : suitMap.values()){
            if(suitCards.size() >= 5){
                Result r = new Result();
                r.setName = "Flush";
                r.cards = suitCards.toArray(new String[0]);
                return r;
            }
        }

        // check straight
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

                Result r = new Result();
                r.setName = "Straight";
                r.cards = straightCards.toArray(new String[0]);
                return r;
            }
        }

// check three of a kind
        for (Map.Entry<String, Integer> entry : rankCount.entrySet()) {

            if (entry.getValue() >= 3) {

                List<String> threeCards = new ArrayList<>();

                for (String card : cards) {
                    String rank = card.substring(0, card.length() - 1);

                    if (rank.equals(entry.getKey())) {
                        threeCards.add(card);
                    }
                }

                Result r = new Result();
                r.setName = "Three Of a Kind";
                r.cards = threeCards.toArray(new String[0]);
                return r;
            }
        }

// check pair
        for (Map.Entry<String, Integer> entry : rankCount.entrySet()) {

            if (entry.getValue() >= 2) {

                List<String> pairCards = new ArrayList<>();

                for (String card : cards) {
                    String rank = card.substring(0, card.length() - 1);

                    if (rank.equals(entry.getKey())) {
                        pairCards.add(card);
                    }
                }

                Result r = new Result();
                r.setName = "Pair";
                r.cards = pairCards.toArray(new String[0]);
                return r;
            }
        }

// check single card (highest card)
        String highestCard = null;
        int highestValue = -1;

        for (String card : cards) {

            String rank = card.substring(0, card.length() - 1);

            int value = getRankValue(rank);

            if (value > highestValue) {
                highestValue = value;
                highestCard = card;
            }
        }

        Result r = new Result();
        r.setName = "Single Card";
        r.cards = new String[]{highestCard};

        return r;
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
}

