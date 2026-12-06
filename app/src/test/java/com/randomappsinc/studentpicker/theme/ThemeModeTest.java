package com.randomappsinc.studentpicker.theme;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ThemeModeTest {

    @Test
    public void lightConstant() {
        assertEquals(0, ThemeMode.LIGHT);
    }

    @Test
    public void darkConstant() {
        assertEquals(1, ThemeMode.DARK);
    }

    @Test
    public void followSystemConstant() {
        assertEquals(2, ThemeMode.FOLLOW_SYSTEM);
    }

    @Test
    public void constantsAreDistinct() {
        assertEquals(0, ThemeMode.LIGHT);
        assertEquals(1, ThemeMode.DARK);
        assertEquals(2, ThemeMode.FOLLOW_SYSTEM);
    }
}
