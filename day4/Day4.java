package day4;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;

import library.FileOpener;

public class Day4 {

    private static long totalInstructions = 0;
    private static ArrayList<Integer> barcodeSequences = new ArrayList<>();

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(4, true);

        HashSet<Character> barCodeColors = new HashSet<>();
        for (String line : input) {
            barCodeColors = new HashSet<>();
            barcodeSequences = new ArrayList<>();
            for (char c : line.toCharArray()) {
                if (c != '?') {
                    barCodeColors.add(c);
                }
            }
            if (barCodeColors.size() == 0) {
                totalInstructions++;
                continue;
            }
            System.out.println(barCodeColors);
            getPossibleBarCodes(barCodeColors, line);
            barcodeSequences.sort(Comparator.naturalOrder());
            totalInstructions += barcodeSequences.get(0);
        }

        System.out.println(input);
        System.out.println(totalInstructions);
    }

    private static void getPossibleBarCodes(HashSet<Character> barCodeColors, String line) {
        // System.out.println(line);
        if (line.contains("?")) {
            for (char c : barCodeColors) {
                getPossibleBarCodes(barCodeColors, line.replaceFirst("\\?", Character.toString(c)));
            }
        } else {
            barcodeSequences.add(getBarcodeSequence(line));
            return;
        }

        return;
    }

    private static int getBarcodeSequence(String barCode) {
        int sequenceLenght = 0;
        while (sequenceLenght < barCode.length()) {
            String sequence = barCode.substring(0,sequenceLenght);
            sequenceLenght = sequence.length();
            sequenceLenght++;
            for(int i = sequenceLenght; i < barCode.length(); i+=sequenceLenght){
                if(i+sequenceLenght > barCode.length()){
                    for(int j = 0; j < barCode.substring(i).length(); j++){
                        if(barCode.substring(i, i+sequenceLenght).charAt(j) != sequence.charAt(j)){
                            return -1;
                        }
                    }
                    return sequenceLenght;
                }
                if(!barCode.substring(i, i+sequenceLenght).equals(sequence)){
                    return -1;
                }
            }
        }
        return sequenceLenght;
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
