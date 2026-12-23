package com.library;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {
    @Test void welcomesByName() {
        assertTrue(Main.welcome(" Asha ").endsWith(", Asha!"));
    }

    @Test void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> Main.welcome("  "));
    }
}
