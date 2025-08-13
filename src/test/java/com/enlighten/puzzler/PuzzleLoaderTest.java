package com.enlighten.puzzler;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.LineNumberReader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

class PuzzleLoaderTest {
    @Test
    public void testParseDimensions() throws IOException {
        LineNumberReader reader = new LineNumberReader(new StringReader("5x5\n"));
        int[] dimensions = PuzzleLoader.parseDimensions(reader);
        assertNotNull(dimensions);
        assertEquals(5, dimensions[0]);
        assertEquals(5, dimensions[1]);
        reader.close();

        // Test with another valid input
        reader = new LineNumberReader(new StringReader("10x20"));
        int[] anotherDimensions = PuzzleLoader.parseDimensions(reader);
        assertNotNull(anotherDimensions);
        assertEquals(10, anotherDimensions[0]);
        assertEquals(20, anotherDimensions[1]);
        reader.close();

        // Test with invalid input
        LineNumberReader lnr = new LineNumberReader(new StringReader("axb"));
        assertThrows(NumberFormatException.class, () -> PuzzleLoader.parseDimensions(lnr));
        lnr.close();

        LineNumberReader lnr2 = new LineNumberReader(new StringReader("5x"));
        assertThrows(IllegalArgumentException.class, () -> PuzzleLoader.parseDimensions(lnr2));
        lnr2.close();
    }

    @Test
    public void testParseBoard() throws Exception {
        LineNumberReader reader = new LineNumberReader(new StringReader(boardMock));
        char[][] board = PuzzleLoader.parseBoard(reader, 5, 5);
        reader.close();

        assertNotNull(board);
        assertEquals(5, board.length);
        assertEquals(5, board[0].length);
        assertEquals('H', board[0][0]);
        assertEquals('X', board[2][4]);
    }

    @Test
    public void testParseWordList() throws Exception {
        LineNumberReader reader = new LineNumberReader(new StringReader(wordsMock));
        var wordList = PuzzleLoader.parseWordList(reader);
        reader.close();

        assertNotNull(wordList);
        assertEquals(4, wordList.size());
        assertTrue(wordList.contains("HELLO"));
        assertTrue(wordList.contains("GOOD"));
        assertTrue(wordList.contains("BYE"));
        assertTrue(wordList.contains("ADD ON"));
    }

    @Test
    public void testLoadPuzzle() throws Exception {
        LineNumberReader reader = new LineNumberReader(new StringReader(puzzleMock));
        Puzzle puzzle = PuzzleLoader.loadPuzzle(reader);
        reader.close();

        assertNotNull(puzzle);

        PuzzleBoard puzzleBoard = puzzle.getPuzzleBoard();
        assertNotNull(puzzleBoard);
        assertEquals(5, puzzleBoard.getWidth());
        assertEquals(5, puzzleBoard.getHeight());
        assertEquals('H', puzzleBoard.getLetter(0, 0));
        assertEquals('X', puzzleBoard.getLetter(2, 4));


        assertEquals(3, puzzle.getWordList().size());
        assertTrue(puzzle.getWordList().contains("HELLO"));
        assertTrue(puzzle.getWordList().contains("GOOD"));
        assertTrue(puzzle.getWordList().contains("BYE"));
    }

    private static final String boardMock = """
            H A S D F
            G E Y B H
            J K L Z X
            C V B L N
            G O O D O
            """;

    private static final String wordsMock = """
            HELLO
            GOOD
            BYE
            ADD ON
              
            """;

    private static final String puzzleMock = """
            5x5
            H A S D F
            G E Y B H
            J K L Z X
            C V B L N
            G O O D O
            HELLO
            GOOD
            BYE
            """;
}