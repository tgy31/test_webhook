package fr.uge.sender;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void averageOfTwoValues() {
        assertEquals(1.0, new Main().average(new int[] {1, 2}));
    }

    @Test
    void guestIsNotAdmin() {
        assertFalse(new Main().isAdmin("guest"));
    }

    @Test
    void sumOfThreeValues() {
        assertEquals(6, new Main().sum(List.of(1, 2, 3)));
    }

    @Test
    void factorialOfFive() {
        assertEquals(120, new Main().factorial(5));
    }

    @Test
    void bucketIsInRange() {
        var bucket = new Main().bucket("hello", 10);
        assertTrue(bucket >= 0 && bucket < 10);
    }
}