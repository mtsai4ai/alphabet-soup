package com.enlighten.puzzler;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doReturn;

class PuzzleBoardTest {
    PuzzleBoard realBoard = new PuzzleBoard(5,5, board);

    @Test
    public void testLocateLetter() {
        Coordinate result = realBoard.locateLetter('H', 0, 0);
        assertEquals(new Coordinate(0, 0), result);

        result = realBoard.locateLetter('D', 0, 0);
        assertEquals(new Coordinate(0, 3), result);

        result = realBoard.locateLetter('D', 0, 4);
        assertEquals(new Coordinate(1, 4), result);

        result = realBoard.locateLetter('D', 1, 5);
        assertEquals(new Coordinate(2, 4), result);

        result = realBoard.locateLetter('D', 2, 5);
        assertEquals(new Coordinate(4, 3), result);

        result = realBoard.locateLetter('D', 4, 4);
        assertNull(result);

        result = realBoard.locateLetter('I', 0, 0);
        assertNull(result);
    }

    @Test
    public void testMatchDownRightDiagonal() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);

        Coordinate startPosition = new Coordinate(0, 0);
        Coordinate expectedPosition = new Coordinate(4, 4);
        String word = "HELLO";
        doReturn(new Coordinate(4,4))
                .when(spyBoard)
                .match(startPosition, word, 1, 1);

        Coordinate endPosition = spyBoard.matchWord(startPosition, word);
        assertNotNull(endPosition);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchDownLeftDiagonal() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);
        Coordinate startPosition = new Coordinate(4, 0);
        Coordinate expectedPosition = new Coordinate(0, 4);
        String word = "HELLO";
        doReturn(new Coordinate(0,4))
                .when(spyBoard)
                .match(startPosition, word, -1, 1);
        Coordinate endPosition = spyBoard.matchWord(startPosition, word);
        assertNotNull(endPosition);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testSearchWord() {
        List<Coordinate> result = realBoard.search("NOTFOUND");
        assertTrue(result.isEmpty(), "Expected empty result for 'NOTFOUND' but got: " + result);

        result = realBoard.search("HELLO");
        assertNotNull(result);
        assertEquals(List.of(new Coordinate(0, 0), new Coordinate(4, 4)), result);

        result = realBoard.search("NO");
        assertEquals(List.of(new Coordinate(3, 4), new Coordinate(4, 4)), result);

        result = realBoard.search("GOOD");
        assertEquals(List.of(new Coordinate(4, 0), new Coordinate(4, 3)), result);

        result = realBoard.search("ADD NO");
        assertEquals(List.of(new Coordinate(0, 4), new Coordinate(4, 4)), result);
    }

    @BeforeAll
    public static void setUp() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }

    private static final char[][] board = {
        {'H', 'A', 'S', 'D', 'A'},
        {'G', 'E', 'Y', 'B', 'D'},
        {'J', 'K', 'L', 'Z', 'D'},
        {'C', 'V', 'B', 'L', 'N'},
        {'G', 'O', 'O', 'D', 'O'}
    };
}