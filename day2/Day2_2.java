package day2;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

import library.FileOpener;

public class Day2_2 {

    private static String waypointsPattern = "oygbvr";
    private static char currentPos = 'r';
    private static int totalMoves = 0;

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(2, false);


        //char[] line = Arrays.sort(input.get(0).toCharArray(), Comparator.comparingInt(c -> waypointsPattern.indexOf(c)));
        Character[] inputChars = input.get(0).chars().mapToObj(c -> (char) c).toArray(Character[]::new);
        Arrays.sort(inputChars, Comparator.comparingInt((Character c) -> waypointsPattern.indexOf(c)).reversed());


        for (char c : inputChars) {
            int currentMoves = (waypointsPattern.indexOf(c) - waypointsPattern.indexOf(currentPos) + waypointsPattern.length()) % waypointsPattern.length();

            // System.out.println(currentMoves);

            if (currentMoves == 0) {
                currentMoves = waypointsPattern.length();
            }
            totalMoves += currentMoves;
            currentPos = c;
        }
        System.out.println();
        System.out.println(totalMoves);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
