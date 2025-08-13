package com.enlighten.puzzler;

import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.List;

/**
 * PuzzleLoader is responsible for loading a puzzle from a text file.
 * It reads the dimensions of the puzzle board and the letters from the file.
 * It also reads the list of words to search for in the puzzle in the 3rd section of the file.
 *
 * Note: It is assumed the input file is well-formed.  Minimal validation is performed.
 */
public class PuzzleLoader {
    //private constructor to prevent instantiation
    private PuzzleLoader() {
    }

    /**
     * Loads a puzzle from the specified file.
     * The file should contain the dimensions of the puzzle board in the first line,
     * followed by the letters of the board in subsequent lines, and finally the list of words to search for.
     *
     * @param fileName the name of the file containing the puzzle
     * @return a Puzzle object containing the loaded puzzle board and word list
     * @throws IOException if an error occurs while reading the file
     */
    public static Puzzle loadPuzzle(String fileName) throws IOException {
        // 1. Open the file using LineNumberReader
        LineNumberReader lnr = new LineNumberReader(new FileReader(fileName));

        // 2. Load the puzzle from the reader
        return loadPuzzle(lnr);
    }

    public static Puzzle loadPuzzle(LineNumberReader reader) throws IOException {
        // 1. Read the first line to get the dimensions of the puzzle board
        int[] dimensions = parseDimensions(reader);
        int width = dimensions[0];
        int height = dimensions[1];

        // 2. Parse the board from the next lines
        char[][] board = parseBoard(reader, width, height);

        // 3. Parse the word list from the remaining lines
        List<String> wordList = parseWordList(reader);

        // 4. Create and return a Puzzle object
        return new Puzzle(new PuzzleBoard(width, height, board), wordList);
    }

    static int[] parseDimensions(LineNumberReader lnr) throws IOException {
        String dimensions = lnr.readLine();
        //assuming the line is well-formed with the format "widthxheight"
        String[] parts = dimensions.split("x");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid dimensions format: " + dimensions);
        }
        int width = Integer.parseInt(parts[0]);
        int height = Integer.parseInt(parts[1]);
        return new int[]{width, height};
    }

    static char[][] parseBoard(LineNumberReader lnr, int width, int height) throws IOException {
        char[][] board = new char[width][height];
        for (int row = 0; row < height; row++) {
            String line = lnr.readLine();
            //assuming the line is well-formed with the correct length as space-separated characters
            for (int col = 0; col < width; col++) {
                board[row][col] = line.charAt(2*col);
            }
        }
        return board;
    }

    static List<String> parseWordList(LineNumberReader lnr) throws IOException {
        List<String> wordList = new ArrayList<>();
        String line;
        while ((line = lnr.readLine()) != null) {
            //assuming each line contains a single word
            String word = line.trim();
            if (!word.isEmpty()) {
                wordList.add(word);
            }
        }
        return wordList;
    }
}
