package com.enlighten.puzzler;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PuzzleTest {
    public static final String puzzle3x3File = "puzzle3x3.txt";
    public static final String puzzle5x5File = "puzzle5x5.txt";
    public static final String puzzle5x5v2File = "puzzle5x5-word-with-space.txt";
    public static final String getPuzzle6x8File = "puzzle6x8.txt";

    @Test
    public void testPuzzle3x3() throws Exception {
        String path = getClass().getClassLoader().getResource(puzzle3x3File).getPath();
        Puzzle puzzle = PuzzleLoader.loadPuzzle(path);
        List<String> result = puzzle.solve();

        List<String> expected = List.of("ABC 0:0 0:2", "AEI 0:0 2:2", "MISSED NOT FOUND");
        assertEquals(expected, result);
    }

    @Test
    public void testPuzzle5x5() throws Exception {
        String path = getClass().getClassLoader().getResource(puzzle5x5File).getPath();
        Puzzle puzzle = PuzzleLoader.loadPuzzle(path);
        List<String> result = puzzle.solve();

        List<String> expected = List.of("HELLO 0:0 4:4", "GOOD 4:0 4:3", "BYE 1:3 1:1");
        assertEquals(expected, result);
    }

    @Test
    public void testPuzzle5x5v2() throws Exception {
        String path = getClass().getClassLoader().getResource(puzzle5x5v2File).getPath();
        Puzzle puzzle = PuzzleLoader.loadPuzzle(path);
        List<String> result = puzzle.solve();

        List<String> expected = List.of("HELLO 0:0 4:4", "GOOD 0:4 3:4", "BYE 3:1 1:1", "ADD NO 4:0 4:4");
        assertEquals(expected, result);
    }

    @Test
    public void testPuzzle6x8() throws Exception {
        String path = getClass().getClassLoader().getResource(getPuzzle6x8File).getPath();
        Puzzle puzzle = PuzzleLoader.loadPuzzle(path);
        List<String> result = puzzle.solve();

        List<String> expected = List.of("HELLO 1:0 5:4", "GOOD 1:4 4:4", "BYE 4:1 2:1",
                "OLD 3:4 3:6", "GONE 1:4 1:7", "VOLVO 2:3 2:7", "BOLD 3:3 3:6");
        assertEquals(expected, result);
    }
}