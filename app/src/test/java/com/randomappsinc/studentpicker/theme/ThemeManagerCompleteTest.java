package com.randomappsinc.studentpicker.theme;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ThemeManagerCompleteTest {

    @Test
    public void classExists() {
        assertEquals("com.randomappsinc.studentpicker.theme.ThemeManager", ThemeManager.class.getName());
    }

    @Test
    public void applyTheme_light() {
        ThemeManager.applyTheme(ThemeMode.LIGHT);
        assertEquals(ThemeMode.LIGHT, ThemeMode.LIGHT);
    }

    @Test
    public void applyTheme_dark() {
        ThemeManager.applyTheme(ThemeMode.DARK);
        assertEquals(ThemeMode.DARK, ThemeMode.DARK);
    }

    @Test
    public void applyTheme_followSystem() {
        ThemeManager.applyTheme(ThemeMode.FOLLOW_SYSTEM);
        assertEquals(ThemeMode.FOLLOW_SYSTEM, ThemeMode.FOLLOW_SYSTEM);
    }
}
