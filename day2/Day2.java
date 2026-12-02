package day2;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day2 {

    private static String waypointsPattern = "roygbv";
    private static char currentPos = 'r';
    private static int totalMoves = 0;

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(2, false);

        for (String line : input) {
            for (char c : line.toCharArray()) {
                int currentMoves = (waypointsPattern.indexOf(c) - waypointsPattern.indexOf(currentPos)
                        + waypointsPattern.length()) % waypointsPattern.length();

                //System.out.println(currentMoves);

                if (currentMoves == 0) {
                    currentMoves = waypointsPattern.length();
                }
                totalMoves += currentMoves;
                currentPos = c;
            }
        }
        //System.out.println(input);
        System.out.println(totalMoves);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
