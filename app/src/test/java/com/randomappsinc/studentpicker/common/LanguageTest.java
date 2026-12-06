package com.randomappsinc.studentpicker.common;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class LanguageTest {

    @Test
    public void languageConstantsHaveExpectedValues() {
        assertEquals(-1, Language.DEFAULT);
        assertEquals(0, Language.ENGLISH);
        assertEquals(1, Language.SPANISH);
        assertEquals(2, Language.FRENCH);
        assertEquals(3, Language.JAPANESE);
        assertEquals(4, Language.PORTUGUESE);
        assertEquals(5, Language.CHINESE);
        assertEquals(6, Language.GERMAN);
        assertEquals(7, Language.ITALIAN);
        assertEquals(8, Language.KOREAN);
        assertEquals(9, Language.HINDI);
        assertEquals(10, Language.BENGALI);
        assertEquals(11, Language.RUSSIAN);
        assertEquals(12, Language.NORWEGIAN);
    }
}
