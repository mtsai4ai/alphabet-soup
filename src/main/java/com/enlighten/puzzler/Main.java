package com.enlighten.puzzler;

import java.io.IOException;
import java.util.List;

/**
 * Main class to run the puzzle in a jar file
 */
public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            usage();
        };

        String fileName = args[0];
        System.out.println("Puzzle file: " + fileName);

        try {
            Puzzle puzzle = PuzzleLoader.loadPuzzle(fileName);
            puzzle.solve();
        } catch (IOException e) {
            System.err.println("Failed to load puzzle: " + e.getMessage());
        }
    }

    private static void usage() {
        System.err.println("Usage: java -jar alphabet-soup-1.0.jar.jar <file name>");
        System.exit(1);
    }
}