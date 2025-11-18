package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BinarySearchTest {

    private final BinarySearch bs = new BinarySearch();

    @Test
    @DisplayName("T0: Empty array -> base case right<left")
    void emptyArrayBaseCase() {
        Integer[] a = new Integer[0];
        assertEquals(-1, bs.find(a, 42));
    }

    @Test
    @DisplayName("T1: Direct hit at median")
    void foundAtMedian() {
        Integer[] a = {1, 3, 5, 7, 9}; // median = 5
        assertEquals(2, bs.find(a, 5));
    }

    @Test
    @DisplayName("T2: comp<0 -> go left; miss")
    void goLeftAndMiss() {
        Integer[] a = {10, 20, 30, 40, 50}; // 15 is left of 20, then base case
        assertEquals(-1, bs.find(a, 15));
    }

    @Test
    @DisplayName("T3: comp>0 -> go right; find deeper")
    void goRightAndFindDeeper() {
        Integer[] a = {1, 4, 6, 8, 10, 12, 13};
        assertEquals(5, bs.find(a, 12));
    }
}
