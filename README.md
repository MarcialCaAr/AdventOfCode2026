# AdventOfCode2025

## Create a puzzle package

Set `DAY` in `library/GetPuzzle.java` to the puzzle number, then run this from the
repository root:

```sh
java library/GetPuzzle.java
```

To compile first, run `javac library/GetPuzzle.java` and then `java library.GetPuzzle`.
Do not pass the day to `javac`; it accepts source files and compiler options, not
program arguments. The generator uses the `DAY` constant.

This creates the corresponding `dayN/` folder and starter classes `DayN.java` and
`DayN_2.java`, following the Day 1 structure with a `LinkedList<String>` and
`FileOpener.opener(N, true).nextLine().split(" ")`. Both classes include runtime
measurement. It does not download or create puzzle input files. Add your test
input as `dayN/input_test.txt`, or change `true` to `false` to read `dayN/input.txt`.
Existing files are left untouched when the generator is run again.
# AdventOfCode2026
