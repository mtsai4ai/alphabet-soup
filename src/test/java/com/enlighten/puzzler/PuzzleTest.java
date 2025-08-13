package com.enlighten.puzzler;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PuzzleTest {
    public static final String puzzle3x3File = "puzzle3x3.txt";
    public static final String puzzle5x5File = "puzzle5x5.txt";

    @Test
    public void testPuzzle3x3() throws Exception {
        String path = getClass().getClassLoader().getResource(puzzle3x3File).getPath();
        Puzzle puzzle = PuzzleLoader.loadPuzzle(path);
        List<String> result = puzzle.solve();
        for (String line : result) {
            System.out.println(line);
        }

        List<String> expected = List.of("ABC 0:0 0:2", "AEI 0:0 2:2", "BAD NOT FOUND");
        assertEquals(expected, result);
    }

    @Test
    public void testPuzzle5x5() throws Exception {
        String path = getClass().getClassLoader().getResource(puzzle5x5File).getPath();
        Puzzle puzzle = PuzzleLoader.loadPuzzle(path);
        List<String> result = puzzle.solve();
        for (String line : result) {
            System.out.println(line);
        }

        List<String> expected = List.of("HELLO 0:0 4:4", "GOOD 4:0 4:3", "BYE 1:3 1:1");
        assertEquals(expected, result);
    }
}