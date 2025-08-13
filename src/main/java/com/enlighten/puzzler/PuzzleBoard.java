package com.enlighten.puzzler;

import java.util.*;

/**
 * Represents a puzzle board for word search puzzles.
 * The board is defined by its width, height, and a 2D grids representing the letters.
 *
 * Note: The PuzzleBoard is immutable as it appears in the real world.
 */
public class PuzzleBoard {
    private final int width;
    private final int height;
    private final char[][] board;

    /**
     * Constructs a PuzzleBoard with the specified width, height, and board configuration.
     *
     * @param width  the width of the board
     * @param height the height of the board
     * @param board  a 2D array representing the letters on the board
     */
    public PuzzleBoard(int height, int width, char[][] board) {
        this.height = height;
        this.width = width;
        this.board = board;
    }

    /**
     * Returns the width of the puzzle board.
     * @return int representing the width of the board
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the height of the puzzle board.
     * @return int representing the height of the board
     */
    public int getHeight() {
        return height;
    }

    /**
     * Returns the letter at the specified coordinates on the board.
     *
     * @param row the row-coordinate (row index)
     * @param col the column-coordinate (column index)
     * @return the letter at the specified coordinates
     */
    public char getLetter(int row, int col) {
        if (row < 0 || row >= height || col < 0 || col >= width) {
            throw new IndexOutOfBoundsException("Coordinates out of bounds: (" + row + ", " + col + ")");
        }

        return board[row][col];
    }

    /**
     * Searches for a list of words in the puzzle board.
     * The search is performed in horizontal, vertical, and diagonal directions.
     * @param words the list of words to search for
     * @return a map where the key is the word and the value is a list of coordinates
     *         representing the start and end positions of the word,
     *         or an empty list if the word is not found.
     */
    public Map<String, List<Coordinate>> search(List<String> words) {
        if (words == null || words.isEmpty()) {
            return Collections.emptyMap();
        }

        //use LinkedHashMap to maintain insertion order
        Map<String, List<Coordinate>> resultMap = new LinkedHashMap<>(words.size());
        for (String word : words) {
            List<Coordinate> result = search(word);
            resultMap.put(word, result);
        }
        return resultMap;
    }

    /**
     * Searches for a word in the puzzle board.
     * The search is performed in horizontal, vertical, and diagonal directions.
     *
     * @param word the word to search for
     * @return a list of coordinates representing the start and end positions of the word,
     *         or empty list if the word is not found
     */
    public List<Coordinate> search(String word) {
        //no need to search for empty word
        if (word == null || word.isEmpty()) {
            return Collections.emptyList();
        }

        //Normalize the word to uppercase
        word = word.toUpperCase();

        //Normalize compound word delimited by space
        String[] parts = word.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            sb.append(part.trim());
        }
        word = sb.toString();

        //anchor position is the first letter of the word
        Coordinate startPosition = locateLetter(word.charAt(0), 0, 0);
        if (startPosition == null) {
            //failed to find the first letter, no need to continue
            return Collections.emptyList();
        }

        Coordinate endPosition = null;
        while ((endPosition = matchWord(startPosition, word)) == null) {
            startPosition = locateLetter(word.charAt(0), startPosition.getRow(), startPosition.getColumn() + 1);
            if (startPosition == null) {
                break;
            }
        }

        if (endPosition != null) {
            return List.of(startPosition, endPosition);
        }

        return Collections.emptyList();
    }

    /**
     * Locates the first occurrence of a letter starting from the specified row and column.
     * It searches in the current row first, then continues to search in subsequent rows.
     *
     * @param letter    the letter to locate
     * @param rowStart  the starting row index
     * @param colStart  the starting column index
     * @return a Coordinate representing the position of the letter, or null if not found
     */
    public Coordinate locateLetter(char letter, int rowStart, int colStart) {
        // iterate over incomplete row first
        for (int col = colStart; col < width; col++) {
            if (board[rowStart][col] == letter) {
                return new Coordinate(rowStart, col);
            }
        }

        // if not found, iterate over complete rows
        for (int row = rowStart+1; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (board[row][col] == letter) {
                    return new Coordinate(row, col);
                }
            }
        }

        return null;
    }

    /**
     * Matches a word starting from the given position in all possible directions.
     * It searches in horizontal, vertical, and diagonal directions.
     *
     * Implementation details:
     *   The first attempt was to match the word in direction order as in the current code,
     *   with each direction having its own forward and backward search algorithm.
     *   During the implementation, a common pattern emerged from the individual directional searches.
     *   This pattern was refactored into a single method {@link #match(Coordinate, String, int, int)}
     *   that underpins all directional searches. As such, the current method can be refactored into
     *   for-loops over rowStep and colStep. But it has been kept as is to maintain the original
     *   structure and clarity of the code.
     *
     * @param startPosition the starting position of the word
     * @param word          the word to match
     * @return the end position of the matched word or null if not found
     */
    public Coordinate matchWord(Coordinate startPosition, String word) {
        //1. search in horizontal direction
        Coordinate endPosition = matchInHorizontal(startPosition, word);

        //2. if not found, search in vertical direction
        if (endPosition == null) {
            endPosition = matchInVertical(startPosition, word);
        }

        //3. if not found, search in down-right diagonal direction
        if (endPosition == null) {
            endPosition = matchInDownRightDiagonal(startPosition, word);
        }

        //4. if not found, search in down-left diagonal direction
        if (endPosition == null) {
            endPosition = matchInDownLeftDiagonal(startPosition, word);
        }

        return endPosition;
    }

    /**
     * Matches a word in the horizontal direction.
     * It first searches forward (right) and then backward (left).
     *
     * @param startPosition the starting position of the word
     * @param word          the word to match
     * @return the end position of the matched word or null if not found
     */
    Coordinate matchInHorizontal(Coordinate startPosition, String word) {
        //forward search
        Coordinate endPostion = match(startPosition, word, 0, 1);
        if (endPostion != null) {
            return endPostion;
        }

        //backward search if word not found in forward search
        endPostion = match(startPosition, word, 0, -1);
        return endPostion;
    }

    /**
     * Matches a word in the vertical direction.
     * It first searches forward (down) and then backward (up).
     *
     * @param startPosition the starting position of the word
     * @param word          the word to match
     * @return the end position of the matched word or null if not found
     */
    Coordinate matchInVertical(Coordinate startPosition, String word) {
       //forward search
        Coordinate endPostion = match(startPosition, word, 1, 0);
        if (endPostion != null) {
            return endPostion;
        }

        //backward search if word not found in forward search
        endPostion = match(startPosition, word, -1, 0);
        return endPostion;
    }

    /**
     * Matches a word in the down-right diagonal direction.
     * It first searches forward (down-right) and then backward (up-left).
     *
     * @param startPosition the starting position of the word
     * @param word          the word to match
     * @return the end position of the matched word or null if not found
     */
    Coordinate matchInDownRightDiagonal(Coordinate startPosition, String word) {
        //forward search
        Coordinate endPostion = match(startPosition, word, 1, 1);
        if (endPostion != null) {
            return endPostion;
        }

        //backward search if word not found in forward search
        endPostion = match(startPosition, word, -1, -1);
        return endPostion;
    }

    /**
     * Matches a word in the down-left diagonal direction.
     * It first searches forward (down-left) and then backward (up-right).
     *
     * @param startPosition the starting position of the word
     * @param word          the word to match
     * @return the end position of the matched word or null if not found
     */
    Coordinate matchInDownLeftDiagonal(Coordinate startPosition, String word) {
        //forward search;
        Coordinate endPostion = match(startPosition, word, 1, -1);
        if (endPostion != null) {
            return endPostion;
        }

        //backward search if word not found in forward search
        endPostion = match(startPosition, word, -1, 1);
        return endPostion;
    }

    /**
     * Matches a word in the given direction specified by rowStep and colStep.
     * If the word can be matched, it returns the end position of the word.
     * If not, it returns null.
     *
     * @param startPosition the starting position of the word
     * @param word          the word to match
     * @param rowStep       the step in the row direction (1 for down, -1 for up, 0 for no change)
     * @param colStep       the step in the column direction (1 for right, -1 for left, 0 for no change)
     * @return the end position of the matched word or null if not found
     */
    Coordinate match(Coordinate startPosition, String word, int rowStep, int colStep) {
        //prevent infinite loop
        if (rowStep == 0 && colStep == 0) {
            throw new IllegalArgumentException("rowStep and colStep cannot both be zero");
        }

        //validate rowStep and colStep
        if (Math.abs(rowStep) > 1 || Math.abs(colStep) > 1) {
            throw new IllegalArgumentException("rowStep and colStep can only be -1, 0, or 1");
        }

        //check if the word can fit in the given direction
        int endRow = startPosition.getRow() + (word.length() - 1) * rowStep;
        int endCol = startPosition.getColumn() + (word.length() - 1) * colStep;
        if (endRow < 0 || endRow >= height || endCol < 0 || endCol >= width) {
            return null; //word cannot fit in the given direction
        }

        Coordinate endPostion = null;

        int row = startPosition.getRow();
        int col = startPosition.getColumn();
        for (int i = 0; i < word.length(); i++) {
            if (board[row + i * rowStep][col + i * colStep] != word.charAt(i)) {
                return null; //mismatch found, word not found in this direction
            }
            endPostion = new Coordinate(row + i * rowStep, col + i * colStep);
        }

        return endPostion;
    }
}
