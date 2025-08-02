package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @Test
    public void mainWorks() {
        assertThrows(Main.BoomException.class, Main::main);
    }

}