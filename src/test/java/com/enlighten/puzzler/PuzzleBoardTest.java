package com.enlighten.puzzler;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doReturn;

class PuzzleBoardTest {
    PuzzleBoard realBoard = new PuzzleBoard(5,5, board);
    String wordMock = "MOCK";

    @Test
    public void testGetLetter() {
        assertEquals('H', realBoard.getLetter(0, 0));
        assertEquals('A', realBoard.getLetter(0, 1));
        assertEquals('D', realBoard.getLetter(0, 3));
        assertEquals('O', realBoard.getLetter(4, 4));

        assertThrows(IndexOutOfBoundsException.class, () -> realBoard.getLetter(5, 5));
        assertThrows(IndexOutOfBoundsException.class, () -> realBoard.getLetter(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> realBoard.getLetter(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> realBoard.getLetter(0, 10));
    }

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
    public void testMatchInHorizontal() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);

        Coordinate startPosition = new Coordinate(0, 1);
        Coordinate expectedPosition = new Coordinate(2, 3);
        doReturn(expectedPosition)
                .when(spyBoard)
                .match(any(Coordinate.class), anyString(), eq(0), eq(1));
        Coordinate endPosition = spyBoard.matchInHorizontal(startPosition, wordMock);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchInHorizontalBackward() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);

        Coordinate startPosition = new Coordinate(4, 3);
        Coordinate expectedPosition = new Coordinate(0, 1);
        doReturn(expectedPosition)
                .when(spyBoard)
                .match(any(Coordinate.class), anyString(), eq(0), eq(-1));
        Coordinate endPosition = spyBoard.matchInHorizontal(startPosition, wordMock);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchInVertical() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);

        Coordinate startPosition = new Coordinate(1, 0);
        Coordinate expectedPosition = new Coordinate(3, 0);
        doReturn(expectedPosition)
                .when(spyBoard)
                .match(any(Coordinate.class), anyString(), eq(1), eq(0));
        Coordinate endPosition = spyBoard.matchInVertical(startPosition, wordMock);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchInVerticalBackward() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);

        Coordinate startPosition = new Coordinate(3, 0);
        Coordinate expectedPosition = new Coordinate(1, 0);
        doReturn(expectedPosition)
                .when(spyBoard)
                .match(any(Coordinate.class), anyString(), eq(-1), eq(0));
        Coordinate endPosition = spyBoard.matchInVertical(startPosition, wordMock);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchDownRightDiagonal() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);

        Coordinate startPosition = new Coordinate(0, 0);
        Coordinate expectedPosition = new Coordinate(4, 4);

        doReturn(new Coordinate(4,4))
                .when(spyBoard)
                .match(startPosition, wordMock, 1, 1);

        Coordinate endPosition = spyBoard.matchWord(startPosition, wordMock);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchDownRightDiagonalBackward() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);
        Coordinate startPosition = new Coordinate(4, 4);
        Coordinate expectedPosition = new Coordinate(0, 0);
        String word = "M";
        doReturn(new Coordinate(0,0))
                .when(spyBoard)
                .match(startPosition, word, -1, -1);
        Coordinate endPosition = spyBoard.matchWord(startPosition, word);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchDownLeftDiagonal() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);
        Coordinate startPosition = new Coordinate(4, 0);
        Coordinate expectedPosition = new Coordinate(0, 4);
        doReturn(new Coordinate(0,4))
                .when(spyBoard)
                .match(startPosition, wordMock, -1, 1);
        Coordinate endPosition = spyBoard.matchWord(startPosition, wordMock);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatchDownLeftDiagonalBackward() throws Exception {
        PuzzleBoard spyBoard = Mockito.spy(realBoard);
        Coordinate startPosition = new Coordinate(0, 4);
        Coordinate expectedPosition = new Coordinate(4, 0);
        String word = "M";
        doReturn(new Coordinate(4,0))
                .when(spyBoard)
                .match(startPosition, word, 1, -1);
        Coordinate endPosition = spyBoard.matchWord(startPosition, word);
        assertEquals(expectedPosition, endPosition);
    }

    @Test
    public void testMatch() {
        Coordinate startPosition = new Coordinate(4, 4);
        Coordinate result = this.matchInAllDirections(startPosition, "NOTFOUND");
        assertNull(result);

        startPosition = new Coordinate(0, 0);
        result = realBoard.match(startPosition, "HELLO", 1, 1);
        assertEquals(new Coordinate(4, 4), result);

        startPosition = new Coordinate(3, 4);
        result = realBoard.match(startPosition, "NO", 1, 0);
        assertEquals(new Coordinate(4, 4), result);

        startPosition = new Coordinate(4, 0);
        result = realBoard.match(startPosition, "GOOD", 0, 1);
        assertEquals(new Coordinate(4, 3), result);

        startPosition = new Coordinate(0, 4);
        result = realBoard.match(startPosition, "ADDNO", 1, 0);
        assertEquals(new Coordinate(4, 4), result);
    }

    private Coordinate matchInAllDirections(Coordinate startPosition, String word) {
        for (int rowStep = -1; rowStep <= 1; rowStep++) {
            for (int colStep = -1; colStep <= 1; colStep++) {
                if (rowStep == 0 && colStep == 0) continue; // Skip no movement
                Coordinate endPosition = realBoard.match(startPosition, word, rowStep, colStep);
                if (endPosition != null) {
                    return endPosition;
                }
            }
        }

        return null;
    }

    @Test
    public void testMatchException() {
        Coordinate startPosition = new Coordinate(0, 0);
        String word = "HELLO";
        assertThrows(IllegalArgumentException.class, () -> {
            realBoard.match(startPosition, word, 0, 0);
        }, "Expected IllegalArgumentException for invalid step values");

        assertThrows(IllegalArgumentException.class, () -> realBoard.match(startPosition, word, 2, 0));
        assertThrows(IllegalArgumentException.class, () -> realBoard.match(startPosition, word, 0, 2));
        assertThrows(IllegalArgumentException.class, () -> realBoard.match(startPosition, word, -2, 0));
        assertThrows(IllegalArgumentException.class, () -> realBoard.match(startPosition, word, 0, -2));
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

        result = realBoard.search("");
        assertTrue(result.isEmpty());

        result = realBoard.search((String)null);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testSearchWordList() {
        Map<String, List<Coordinate>> resultMap = realBoard.search(Collections.emptyList());
        assertTrue(resultMap.isEmpty());
        resultMap = realBoard.search((List<String>)null);
        assertTrue(resultMap.isEmpty());

        List<String> wordList = List.of("HELLO", "NO", "GOOD", "ADD NO");
        Map<String, List<Coordinate>> expectedMap = Map.of(
            "HELLO", List.of(new Coordinate(0, 0), new Coordinate(4, 4)),
            "NO", List.of(new Coordinate(3, 4), new Coordinate(4, 4)),
            "GOOD", List.of(new Coordinate(4, 0), new Coordinate(4, 3)),
            "ADD NO", List.of(new Coordinate(0, 4), new Coordinate(4, 4))
        );

        resultMap = realBoard.search(wordList);
        assertEquals(expectedMap.size(), resultMap.size());
        assertEquals(expectedMap, resultMap);
    }

    private static final char[][] board = {
        {'H', 'A', 'S', 'D', 'A'},
        {'G', 'E', 'Y', 'B', 'D'},
        {'J', 'K', 'L', 'Z', 'D'},
        {'C', 'V', 'B', 'L', 'N'},
        {'G', 'O', 'O', 'D', 'O'}
    };
}