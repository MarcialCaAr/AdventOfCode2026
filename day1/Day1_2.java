package day1;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import library.FileOpener;

public class Day1_2 {

    static HashMap<Integer, Integer> dataSet = new HashMap<>();

    private static void run() throws NumberFormatException {
        ArrayList<String> input = FileOpener.streamOpener(1, false);

        for (String line : input) {
            dataSet.put(Integer.parseInt(line), dataSet.getOrDefault(Integer.parseInt(line), 0) + 1);
        }

        List<Integer> top3 = dataSet.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.naturalOrder())).limit(3).map(Map.Entry::getKey).toList();


        // System.out.println(dataSet.entrySet());
        long sum = 1;
        for(Integer key : top3) {
            sum *= key;
        }
        // System.out.println(top3);
        System.out.println("Sum of top 3: " + sum);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
