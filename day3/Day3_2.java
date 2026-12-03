package day3;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;

import library.FileOpener;
import library.Tuple;

public class Day3_2 {

    private static ArrayList<Tuple<Integer, Integer>> treeList = new ArrayList<>();
    private static ArrayList<Long> squareSizes = new ArrayList<>();
    private static char[][] board;

    private static void run() {
        board = FileOpener.streamOpener(7, false).stream().map(String::toCharArray).toArray(char[][]::new);

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[j][i] == '#') {
                    treeList.add(new Tuple<Integer, Integer>(j, i));
                }
            }
        }

        getAllSquares();

        squareSizes.sort(Comparator.reverseOrder());

        System.out.println(squareSizes);
    }

    private static int getAllSquares() {
        for (int i = 0; i < treeList.size(); i++) {
            for (int j = i; j < treeList.size(); j++) {
                Tuple<Integer, Integer> corner1 = treeList.get(i);
                Tuple<Integer, Integer> corner2 = treeList.get(j); 
                long width = Math.abs(corner1.getFirst() - corner2.getFirst());
                long height = Math.abs(corner1.getSecond() - corner2.getSecond());

                if(width == height && width > 0){
                    squareSizes.add(width*height);
                }
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
