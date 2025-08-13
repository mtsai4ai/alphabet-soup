package com.enlighten.puzzler;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateTest {
    @Test
    public void testGetters() {
        Coordinate coordinate = new Coordinate(3, 5);
        assertEquals(3, coordinate.getRow());
        assertEquals(5, coordinate.getColumn());
    }

    @Test
    public void testToString() {
        Coordinate coordinate = new Coordinate(3, 5);
        assertEquals("3:5", coordinate.toString());
    }

    @Test
    public void testEquals() {
        Coordinate coordinate1 = new Coordinate(3, 5);
        Coordinate coordinate2 = new Coordinate(3, 5);
        Coordinate coordinate3 = new Coordinate(4, 5);

        assertEquals(coordinate1, coordinate1);
        assertEquals(coordinate1, coordinate2);
        assertNotEquals(coordinate1, coordinate3);
        assertNotEquals(coordinate2, coordinate3);

        Coordinate coordinate = new Coordinate(7, 5);
        assertNotEquals(new Object(), coordinate);
        assertNotEquals(null, coordinate);
    }

    @Test
    public void testHashCode() {
        Coordinate coordinate1 = new Coordinate(3, 5);
        Coordinate coordinate2 = new Coordinate(3, 5);
        Coordinate coordinate3 = new Coordinate(4, 5);
        assertEquals(coordinate1.hashCode(), coordinate2.hashCode());
        assertNotEquals(coordinate1.hashCode(), coordinate3.hashCode());
        assertNotEquals(coordinate2.hashCode(), coordinate3.hashCode());
    }
}