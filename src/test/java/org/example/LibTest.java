package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class LibTest {

    @Test
    public void liberals() {
        assertDoesNotThrow(Lib::liberals);
    }
}