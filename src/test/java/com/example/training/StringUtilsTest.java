package com.example.training;

import com.example.training.util.StringUtils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @Test
    void capitalize_handlesNormalString() {
        assertEquals("Alice", StringUtils.capitalize("alice"));
        assertEquals("Bob", StringUtils.capitalize("BOB"));
    }

    @Test
    void capitalize_handlesEdgeCases() {
        assertNull(StringUtils.capitalize(null));
        assertEquals("", StringUtils.capitalize(""));
        assertEquals("A", StringUtils.capitalize("a"));
    }

    @Test
    void isBlank_detectsEmptyAndNull() {
        assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
        assertFalse(StringUtils.isBlank("text"));
    }

    @Test
    void truncate_shortensLongStrings() {
        assertEquals("Hello...", StringUtils.truncate("Hello World", 8));
        assertEquals("Short", StringUtils.truncate("Short", 10));
    }
}
