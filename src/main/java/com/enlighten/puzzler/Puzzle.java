package com.enlighten.puzzler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a word search puzzle.
 * It contains a puzzle board and a list of words to search for.
 */
public class Puzzle {
    private final PuzzleBoard puzzleBoard;
    private final List<String> wordList;

    /**
     * Constructs a Puzzle with the specified puzzle board and word list.
     *
     * @param puzzleBoard the puzzle board containing the letters
     * @param wordList    the list of words to search for in the puzzle board
     */
    public Puzzle(PuzzleBoard puzzleBoard, List<String> wordList) {
        this.puzzleBoard = puzzleBoard;
        this.wordList = wordList;
    }

    /**
     * Returns the puzzle board of this puzzle.
     *
     * @return the PuzzleBoard object representing the puzzle board
     */
    public PuzzleBoard getPuzzleBoard() {
        return puzzleBoard;
    }

    /**
     * Returns the list of words to search for in the puzzle.
     *
     * @return a List of Strings representing the words to search for
     */
    public List<String> getWordList() {
        return wordList;
    }

    /**
     * Solves the puzzle by searching for each word in the word list on the puzzle board.
     * It returns a list of strings, each containing a word followed by its coordinates on the board.
     * If a word is not found, "NOT FOUND" is appended to the string.
     *
     * The solution is printed to the console and also returned as a List of Strings.
     *
     * @return a List of Strings representing the results of the word search
     */
    public List<String> solve() {
        Map<String, List<Coordinate>> resultMap = puzzleBoard.search(wordList);

        List<String> result = new ArrayList<>();
        for (String word : resultMap.keySet()) {
            List<Coordinate> coordinates = resultMap.get(word);
            String s = word + " " + toString(coordinates);
            if (coordinates.isEmpty()) {;
                s += "NOT FOUND";
            }

            System.out.println(s);
            result.add(s);
        }

        return result;
    }

    private String toString(List<Coordinate> coordinates) {
        if (coordinates == null || coordinates.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder(coordinates.get(0).toString());
        for (int i = 1; i < coordinates.size(); i++) {
            sb.append(" ").append(coordinates.get(i).toString());
        }

        return sb.toString();
    }
}
