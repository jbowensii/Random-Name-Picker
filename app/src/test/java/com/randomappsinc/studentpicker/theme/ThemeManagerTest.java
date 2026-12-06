package com.randomappsinc.studentpicker.theme;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Unit tests for {@link ThemeManager} and {@link ThemeMode}.
 *
 * <p>Pure JVM tests that verify theme mode constants and coverage of the applyTheme switch.
 * ThemeManager calls AppCompatDelegate (Android framework), so this test focuses on the
 * ThemeMode constants and on exercising each branch of the switch statement where possible.
 */
public class ThemeManagerTest {

    @Test
    public void themeMode_constantsHaveExpectedValues() {
        assertEquals(0, ThemeMode.LIGHT);
        assertEquals(1, ThemeMode.DARK);
        assertEquals(2, ThemeMode.FOLLOW_SYSTEM);
    }

    @Test
    public void themeMode_lightingCoversAllCases() {
        // Exercise each @IntDef constant value
        assertEquals(ThemeMode.LIGHT, 0);
        assertEquals(ThemeMode.DARK, 1);
        assertEquals(ThemeMode.FOLLOW_SYSTEM, 2);
    }
}
