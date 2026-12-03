package day3;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

import library.FileOpener;
import library.Tuple;

public class Day3_2 {

    private static ArrayList<Tuple<Integer, Integer>> treeList = new ArrayList<>();
    private static ArrayList<Long> squareSizes = new ArrayList<>();
    private static HashSet<String> squaresSet = new HashSet<>();
    private static char[][] board;

    private static void run() {
        board = FileOpener.streamOpener(3, false).stream().map(String::toCharArray).toArray(char[][]::new);

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[j][i] == '#') {
                    treeList.add(new Tuple<Integer, Integer>(j, i));
                }
            }
        }

        getAllSquares();

        squareSizes.sort(Comparator.reverseOrder());

        // for(var p : squaresSet){
        //     System.err.println(p);
        // }

        System.out.println(squaresSet.size());
    }

    private static int getAllSquares() {
        for (int i = 0; i < treeList.size(); i++) {
            for (int j = i; j < treeList.size(); j++) {
                Tuple<Integer, Integer> corner1 = treeList.get(i);
                Tuple<Integer, Integer> corner2 = treeList.get(j);

                getHorizontalSquares(corner1, corner2);
                getDiagonalSquares(corner1, corner2);
            }
        }

        return 0;
    }

    private static void getHorizontalSquares(Tuple<Integer, Integer> corner1, Tuple<Integer, Integer> corner2) {
        int width = Math.abs(corner1.getFirst() - corner2.getFirst());
        int height = Math.abs(corner1.getSecond() - corner2.getSecond());

        if (width == height && width > 0) {
            Tuple<Integer, Integer> corner3 = new Tuple<Integer, Integer>(corner1.getFirst(), corner2.getSecond());
            Tuple<Integer, Integer> corner4 = new Tuple<Integer, Integer>(corner2.getFirst(), corner1.getSecond());

            if (board[corner3.getFirst()][corner3.getSecond()] == '#' && board[corner4.getFirst()][corner4.getSecond()] == '#') {
                ArrayList<Tuple<Integer, Integer>> squareCorners = new ArrayList<>(List.of(corner1, corner2, corner3, corner4));
                squareCorners.sort(Comparator.reverseOrder());
                squaresSet.add(squareCorners.toString());
            }
        }
    }

    private static void getDiagonalSquares(Tuple<Integer, Integer> corner1, Tuple<Integer, Integer> corner2) {
        int width = corner1.getFirst() - corner2.getFirst();
        int height = corner1.getSecond() - corner2.getSecond();

        if(corner1.getFirst() - height < 0 || corner2.getFirst() - height < 0) return;
        if(corner1.getSecond() + width >= board[corner1.getFirst()].length || corner2.getSecond() + width >= board[corner2.getFirst()].length) return;
        
        Tuple<Integer, Integer> corner3 = new Tuple<Integer, Integer>(corner1.getFirst() - height, corner1.getSecond() + width);
        Tuple<Integer, Integer> corner4 = new Tuple<Integer, Integer>(corner2.getFirst() - height, corner2.getSecond() + width);

        if(corner1.equals(corner3) || corner1.equals(corner4)) return;
        if(corner2.equals(corner3) || corner2.equals(corner4)) return;

        if(corner3.getFirst() < 0 || corner3.getSecond() < 0 || corner4.getFirst() < 0 || corner4.getSecond() < 0) return;
        if(corner3.getFirst() >= board.length || corner3.getSecond() >= board[corner3.getFirst()].length || corner4.getFirst() >= board.length|| corner4.getSecond() >= board[corner4.getFirst()].length) return;

        if (board[corner3.getFirst()][corner3.getSecond()] == '#' && board[corner4.getFirst()][corner4.getSecond()] == '#') {
            ArrayList<Tuple<Integer, Integer>> squareCorners = new ArrayList<>(List.of(corner1, corner2, corner3, corner4));
            squareCorners.sort(Comparator.reverseOrder());
            squaresSet.add(squareCorners.toString());
        }
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}

//2441 too high